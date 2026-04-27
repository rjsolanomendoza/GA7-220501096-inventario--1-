package com.sena.inventario.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sena.inventario.dto.ProductoDTO;
import com.sena.inventario.exception.NegocioException;
import com.sena.inventario.exception.RecursoNoEncontradoException;
import com.sena.inventario.model.Categoria;
import com.sena.inventario.model.Producto;
import com.sena.inventario.repository.CategoriaRepository;
import com.sena.inventario.repository.ProductoRepository;

/**
 * Servicio de negocio para la gestión de Productos.
 * @author SENA Aprendiz
 * @version 1.0.0
 */
@Service
@Transactional
public class ProductoService {

    private static final Logger log = LoggerFactory.getLogger(ProductoService.class);

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProductoService(ProductoRepository productoRepository,
                           CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional(readOnly = true)
    public List<ProductoDTO.Response> obtenerTodos() {
        return productoRepository.findAll()
                .stream().map(this::mapearAResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ProductoDTO.Response obtenerPorId(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto", id));
        return mapearAResponse(producto);
    }

    @Transactional(readOnly = true)
    public ProductoDTO.Response obtenerPorSku(String sku) {
        Producto producto = productoRepository.findBySku(sku)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto con SKU " + sku + " no encontrado"));
        return mapearAResponse(producto);
    }

    @Transactional(readOnly = true)
    public List<ProductoDTO.Response> buscarConFiltros(Long categoriaId, String nombre) {
        return productoRepository.buscarConFiltros(categoriaId, nombre)
                .stream().map(this::mapearAResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<ProductoDTO.Response> obtenerConStockBajo() {
        log.info("Consultando productos con stock bajo");
        return productoRepository.findProductosConStockBajo()
                .stream().map(this::mapearAResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public BigDecimal calcularValorInventario() {
        BigDecimal valor = productoRepository.calcularValorTotalInventario();
        return valor != null ? valor : BigDecimal.ZERO;
    }

    public ProductoDTO.Response crear(ProductoDTO.Request request) {
        log.info("Creando producto con SKU: {}", request.getSku());
        if (productoRepository.existsBySku(request.getSku())) {
            throw new NegocioException("Ya existe un producto con el SKU: " + request.getSku());
        }
        Categoria categoria = categoriaRepository.findById(request.getCategoriaId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoría", request.getCategoriaId()));
        Producto producto = Producto.builder()
                .nombre(request.getNombre())
                .descripcion(request.getDescripcion())
                .sku(request.getSku())
                .precio(request.getPrecio())
                .stock(request.getStock())
                .stockMinimo(request.getStockMinimo() != null ? request.getStockMinimo() : 5)
                .activo(request.getActivo() != null ? request.getActivo() : true)
                .categoria(categoria)
                .build();
        Producto guardado = productoRepository.save(producto);
        log.info("Producto creado con ID: {}", guardado.getId());
        return mapearAResponse(guardado);
    }

    public ProductoDTO.Response actualizar(Long id, ProductoDTO.Request request) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto", id));
        if (!producto.getSku().equals(request.getSku()) &&
            productoRepository.existsBySku(request.getSku())) {
            throw new NegocioException("Ya existe un producto con el SKU: " + request.getSku());
        }
        Categoria categoria = categoriaRepository.findById(request.getCategoriaId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoría", request.getCategoriaId()));
        producto.setNombre(request.getNombre());
        producto.setDescripcion(request.getDescripcion());
        producto.setSku(request.getSku());
        producto.setPrecio(request.getPrecio());
        producto.setStock(request.getStock());
        if (request.getStockMinimo() != null) producto.setStockMinimo(request.getStockMinimo());
        if (request.getActivo() != null) producto.setActivo(request.getActivo());
        producto.setCategoria(categoria);
        return mapearAResponse(productoRepository.save(producto));
    }

    public ProductoDTO.Response actualizarStock(Long id, ProductoDTO.ActualizarStock actualizarStock) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto", id));
        int cantidad = actualizarStock.getCantidad();
        String tipo = actualizarStock.getTipo();
        if ("ENTRADA".equals(tipo)) {
            producto.setStock(producto.getStock() + cantidad);
            log.info("Entrada de stock: {} unidades al producto ID {}", cantidad, id);
        } else if ("SALIDA".equals(tipo)) {
            if (producto.getStock() < cantidad) {
                throw new NegocioException("Stock insuficiente. Stock actual: " + producto.getStock() +
                        ", Cantidad solicitada: " + cantidad);
            }
            producto.setStock(producto.getStock() - cantidad);
            log.info("Salida de stock: {} unidades del producto ID {}", cantidad, id);
        }
        return mapearAResponse(productoRepository.save(producto));
    }

    public void eliminar(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto", id));
        producto.setActivo(false);
        productoRepository.save(producto);
        log.info("Producto ID {} desactivado", id);
    }

    private ProductoDTO.Response mapearAResponse(Producto producto) {
        return ProductoDTO.Response.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .descripcion(producto.getDescripcion())
                .sku(producto.getSku())
                .precio(producto.getPrecio())
                .stock(producto.getStock())
                .stockMinimo(producto.getStockMinimo())
                .activo(producto.getActivo())
                .stockBajo(producto.tieneStockBajo())
                .categoriaId(producto.getCategoria().getId())
                .categoriaNombre(producto.getCategoria().getNombre())
                .fechaCreacion(producto.getFechaCreacion())
                .fechaActualizacion(producto.getFechaActualizacion())
                .build();
    }
}
