package com.sena.inventario;

import com.sena.inventario.dto.CategoriaDTO;
import com.sena.inventario.exception.NegocioException;
import com.sena.inventario.exception.RecursoNoEncontradoException;
import com.sena.inventario.model.Categoria;
import com.sena.inventario.repository.CategoriaRepository;
import com.sena.inventario.service.CategoriaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Pruebas unitarias para CategoriaService.
 *
 * AA2 - Estándares de codificación:
 * Pruebas unitarias con JUnit 5 + Mockito.
 * Patrón AAA: Arrange - Act - Assert.
 *
 * @author SENA Aprendiz
 * @version 1.0.0
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas unitarias - CategoriaService")
class CategoriaServiceTest {

    @Mock
    private CategoriaRepository categoriaRepository;

    @InjectMocks
    private CategoriaService categoriaService;

    private Categoria categoriaEjemplo;
    private CategoriaDTO.Request requestEjemplo;

    @BeforeEach
    void setUp() {
        categoriaEjemplo = Categoria.builder()
                .id(1L)
                .nombre("Electrónica")
                .descripcion("Equipos electrónicos")
                .activa(true)
                .fechaCreacion(LocalDateTime.now())
                .fechaActualizacion(LocalDateTime.now())
                .build();

        requestEjemplo = CategoriaDTO.Request.builder()
                .nombre("Electrónica")
                .descripcion("Equipos electrónicos")
                .activa(true)
                .build();
    }

    // ===================== OBTENER TODAS =====================

    @Test
    @DisplayName("Debe retornar lista vacía cuando no hay categorías")
    void obtenerTodas_sinCategorias_retornaListaVacia() {
        // Arrange
        when(categoriaRepository.findAll()).thenReturn(List.of());

        // Act
        List<CategoriaDTO.Response> resultado = categoriaService.obtenerTodas();

        // Assert
        assertThat(resultado).isEmpty();
        verify(categoriaRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Debe retornar todas las categorías existentes")
    void obtenerTodas_conCategorias_retornaLista() {
        // Arrange
        when(categoriaRepository.findAll()).thenReturn(List.of(categoriaEjemplo));
        when(categoriaRepository.contarProductosPorCategoria(1L)).thenReturn(0L);

        // Act
        List<CategoriaDTO.Response> resultado = categoriaService.obtenerTodas();

        // Assert
        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).getNombre()).isEqualTo("Electrónica");
    }

    // ===================== OBTENER POR ID =====================

    @Test
    @DisplayName("Debe lanzar excepción si la categoría no existe")
    void obtenerPorId_noExiste_lanzaExcepcion() {
        // Arrange
        when(categoriaRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> categoriaService.obtenerPorId(99L))
                .isInstanceOf(RecursoNoEncontradoException.class)
                .hasMessageContaining("99");
    }

    @Test
    @DisplayName("Debe retornar la categoría si existe")
    void obtenerPorId_existe_retornaCategoria() {
        // Arrange
        when(categoriaRepository.findById(1L)).thenReturn(Optional.of(categoriaEjemplo));
        when(categoriaRepository.contarProductosPorCategoria(1L)).thenReturn(3L);

        // Act
        CategoriaDTO.Response resultado = categoriaService.obtenerPorId(1L);

        // Assert
        assertThat(resultado.getId()).isEqualTo(1L);
        assertThat(resultado.getNombre()).isEqualTo("Electrónica");
        assertThat(resultado.getTotalProductos()).isEqualTo(3);
    }

    // ===================== CREAR =====================

    @Test
    @DisplayName("Debe crear categoría cuando el nombre no está duplicado")
    void crear_nombreNuevo_creaCorrectamente() {
        // Arrange
        when(categoriaRepository.existsByNombre("Electrónica")).thenReturn(false);
        when(categoriaRepository.save(any(Categoria.class))).thenReturn(categoriaEjemplo);
        when(categoriaRepository.contarProductosPorCategoria(1L)).thenReturn(0L);

        // Act
        CategoriaDTO.Response resultado = categoriaService.crear(requestEjemplo);

        // Assert
        assertThat(resultado).isNotNull();
        assertThat(resultado.getNombre()).isEqualTo("Electrónica");
        verify(categoriaRepository, times(1)).save(any(Categoria.class));
    }

    @Test
    @DisplayName("Debe lanzar NegocioException si el nombre ya existe")
    void crear_nombreDuplicado_lanzaExcepcion() {
        // Arrange
        when(categoriaRepository.existsByNombre("Electrónica")).thenReturn(true);

        // Act & Assert
        assertThatThrownBy(() -> categoriaService.crear(requestEjemplo))
                .isInstanceOf(NegocioException.class)
                .hasMessageContaining("Electrónica");

        verify(categoriaRepository, never()).save(any());
    }

    // ===================== ELIMINAR =====================

    @Test
    @DisplayName("Debe lanzar NegocioException si la categoría tiene productos")
    void eliminar_conProductos_lanzaExcepcion() {
        // Arrange
        when(categoriaRepository.findById(1L)).thenReturn(Optional.of(categoriaEjemplo));
        when(categoriaRepository.contarProductosPorCategoria(1L)).thenReturn(5L);

        // Act & Assert
        assertThatThrownBy(() -> categoriaService.eliminar(1L))
                .isInstanceOf(NegocioException.class)
                .hasMessageContaining("5");

        verify(categoriaRepository, never()).delete(any());
    }

    @Test
    @DisplayName("Debe eliminar categoría sin productos correctamente")
    void eliminar_sinProductos_eliminaCorrectamente() {
        // Arrange
        when(categoriaRepository.findById(1L)).thenReturn(Optional.of(categoriaEjemplo));
        when(categoriaRepository.contarProductosPorCategoria(1L)).thenReturn(0L);

        // Act
        categoriaService.eliminar(1L);

        // Assert
        verify(categoriaRepository, times(1)).delete(categoriaEjemplo);
    }
}
