package com.sena.inventario.service;

import com.sena.inventario.dto.CategoriaDTO;
import com.sena.inventario.exception.NegocioException;
import com.sena.inventario.exception.RecursoNoEncontradoException;
import com.sena.inventario.model.Categoria;
import com.sena.inventario.repository.CategoriaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio de negocio para la gestión de Categorías.
 * @author SENA Aprendiz
 * @version 1.0.0
 */
@Service
@Transactional
public class CategoriaService {

    private static final Logger log = LoggerFactory.getLogger(CategoriaService.class);

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional(readOnly = true)
    public List<CategoriaDTO.Response> obtenerTodas() {
        log.debug("Obteniendo todas las categorías");
        return categoriaRepository.findAll()
                .stream()
                .map(this::mapearAResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<CategoriaDTO.Response> obtenerActivas() {
        return categoriaRepository.findByActivaTrue()
                .stream()
                .map(this::mapearAResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public CategoriaDTO.Response obtenerPorId(Long id) {
        log.debug("Buscando categoría con ID: {}", id);
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoría", id));
        return mapearAResponse(categoria);
    }

    public CategoriaDTO.Response crear(CategoriaDTO.Request request) {
        log.info("Creando nueva categoría: {}", request.getNombre());
        if (categoriaRepository.existsByNombre(request.getNombre())) {
            throw new NegocioException("Ya existe una categoría con el nombre: " + request.getNombre());
        }
        Categoria categoria = Categoria.builder()
                .nombre(request.getNombre())
                .descripcion(request.getDescripcion())
                .activa(request.getActiva() != null ? request.getActiva() : true)
                .build();
        Categoria guardada = categoriaRepository.save(categoria);
        log.info("Categoría creada con ID: {}", guardada.getId());
        return mapearAResponse(guardada);
    }

    public CategoriaDTO.Response actualizar(Long id, CategoriaDTO.Request request) {
        log.info("Actualizando categoría con ID: {}", id);
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoría", id));
        if (!categoria.getNombre().equals(request.getNombre()) &&
            categoriaRepository.existsByNombre(request.getNombre())) {
            throw new NegocioException("Ya existe una categoría con el nombre: " + request.getNombre());
        }
        categoria.setNombre(request.getNombre());
        categoria.setDescripcion(request.getDescripcion());
        if (request.getActiva() != null) categoria.setActiva(request.getActiva());
        return mapearAResponse(categoriaRepository.save(categoria));
    }

    public void eliminar(Long id) {
        log.info("Eliminando categoría con ID: {}", id);
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Categoría", id));
        Long totalProductos = categoriaRepository.contarProductosPorCategoria(id);
        if (totalProductos > 0) {
            throw new NegocioException("No se puede eliminar la categoría porque tiene " +
                    totalProductos + " producto(s) asociado(s)");
        }
        categoriaRepository.delete(categoria);
        log.info("Categoría eliminada correctamente");
    }

    private CategoriaDTO.Response mapearAResponse(Categoria categoria) {
        Long totalProductos = categoriaRepository.contarProductosPorCategoria(categoria.getId());
        return CategoriaDTO.Response.builder()
                .id(categoria.getId())
                .nombre(categoria.getNombre())
                .descripcion(categoria.getDescripcion())
                .activa(categoria.getActiva())
                .totalProductos(totalProductos.intValue())
                .fechaCreacion(categoria.getFechaCreacion())
                .fechaActualizacion(categoria.getFechaActualizacion())
                .build();
    }
}
