package com.sena.inventario.controller;

import com.sena.inventario.dto.ApiResponse;
import com.sena.inventario.dto.ProductoDTO;
import com.sena.inventario.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * Controlador REST para Productos. (AA5 - Servicios Web)
 * @author SENA Aprendiz
 * @version 1.0.0
 */
@RestController
@RequestMapping("/productos")
@Tag(name = "Productos", description = "API para gestión de productos del inventario")
@CrossOrigin(origins = "*")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    @Operation(summary = "Listar productos con filtros opcionales")
    public ResponseEntity<ApiResponse<List<ProductoDTO.Response>>> obtenerTodos(
            @RequestParam(required = false) Long categoriaId,
            @RequestParam(required = false) String nombre) {
        List<ProductoDTO.Response> productos = (categoriaId != null || nombre != null)
                ? productoService.buscarConFiltros(categoriaId, nombre)
                : productoService.obtenerTodos();
        return ResponseEntity.ok(ApiResponse.exito(productos, "Productos obtenidos correctamente"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto por ID")
    public ResponseEntity<ApiResponse<ProductoDTO.Response>> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.exito(productoService.obtenerPorId(id), "Producto encontrado"));
    }

    @GetMapping("/sku/{sku}")
    @Operation(summary = "Obtener producto por SKU")
    public ResponseEntity<ApiResponse<ProductoDTO.Response>> obtenerPorSku(@PathVariable String sku) {
        return ResponseEntity.ok(ApiResponse.exito(productoService.obtenerPorSku(sku), "Producto encontrado"));
    }

    @GetMapping("/stock-bajo")
    @Operation(summary = "Obtener productos con stock bajo")
    public ResponseEntity<ApiResponse<List<ProductoDTO.Response>>> obtenerConStockBajo() {
        List<ProductoDTO.Response> productos = productoService.obtenerConStockBajo();
        return ResponseEntity.ok(ApiResponse.exito(productos, "Productos con stock bajo: " + productos.size()));
    }

    @GetMapping("/valor-inventario")
    @Operation(summary = "Calcular valor total del inventario")
    public ResponseEntity<ApiResponse<BigDecimal>> calcularValorInventario() {
        return ResponseEntity.ok(ApiResponse.exito(productoService.calcularValorInventario(), "Valor calculado"));
    }

    @PostMapping
    @Operation(summary = "Crear nuevo producto")
    public ResponseEntity<ApiResponse<ProductoDTO.Response>> crear(@Valid @RequestBody ProductoDTO.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.exito(productoService.crear(request), "Producto creado exitosamente"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar producto")
    public ResponseEntity<ApiResponse<ProductoDTO.Response>> actualizar(
            @PathVariable Long id, @Valid @RequestBody ProductoDTO.Request request) {
        return ResponseEntity.ok(ApiResponse.exito(productoService.actualizar(id, request), "Producto actualizado"));
    }

    @PatchMapping("/{id}/stock")
    @Operation(summary = "Registrar entrada o salida de stock")
    public ResponseEntity<ApiResponse<ProductoDTO.Response>> actualizarStock(
            @PathVariable Long id, @Valid @RequestBody ProductoDTO.ActualizarStock request) {
        return ResponseEntity.ok(ApiResponse.exito(productoService.actualizarStock(id, request), "Stock actualizado"));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar (desactivar) producto")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return ResponseEntity.ok(ApiResponse.exito(null, "Producto eliminado exitosamente"));
    }
}
