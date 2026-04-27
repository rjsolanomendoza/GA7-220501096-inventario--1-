package com.sena.inventario.controller;

import com.sena.inventario.dto.ApiResponse;
import com.sena.inventario.dto.CategoriaDTO;
import com.sena.inventario.service.CategoriaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para Categorías. (AA5 - Servicios Web)
 * @author SENA Aprendiz
 * @version 1.0.0
 */
@RestController
@RequestMapping("/categorias")
@Tag(name = "Categorías", description = "API para gestión de categorías de productos")
@CrossOrigin(origins = "*")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    @Operation(summary = "Listar todas las categorías")
    public ResponseEntity<ApiResponse<List<CategoriaDTO.Response>>> obtenerTodas() {
        return ResponseEntity.ok(ApiResponse.exito(categoriaService.obtenerTodas(), "Categorías obtenidas correctamente"));
    }

    @GetMapping("/activas")
    @Operation(summary = "Listar categorías activas")
    public ResponseEntity<ApiResponse<List<CategoriaDTO.Response>>> obtenerActivas() {
        return ResponseEntity.ok(ApiResponse.exito(categoriaService.obtenerActivas(), "Categorías activas obtenidas"));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener categoría por ID")
    public ResponseEntity<ApiResponse<CategoriaDTO.Response>> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.exito(categoriaService.obtenerPorId(id), "Categoría encontrada"));
    }

    @PostMapping
    @Operation(summary = "Crear nueva categoría")
    public ResponseEntity<ApiResponse<CategoriaDTO.Response>> crear(@Valid @RequestBody CategoriaDTO.Request request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.exito(categoriaService.crear(request), "Categoría creada exitosamente"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar categoría")
    public ResponseEntity<ApiResponse<CategoriaDTO.Response>> actualizar(
            @PathVariable Long id, @Valid @RequestBody CategoriaDTO.Request request) {
        return ResponseEntity.ok(ApiResponse.exito(categoriaService.actualizar(id, request), "Categoría actualizada"));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar categoría")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {
        categoriaService.eliminar(id);
        return ResponseEntity.ok(ApiResponse.exito(null, "Categoría eliminada exitosamente"));
    }
}
