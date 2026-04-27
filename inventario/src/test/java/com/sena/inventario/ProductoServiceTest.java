package com.sena.inventario;

import com.sena.inventario.dto.ProductoDTO;
import com.sena.inventario.exception.NegocioException;
import com.sena.inventario.exception.RecursoNoEncontradoException;
import com.sena.inventario.model.Categoria;
import com.sena.inventario.model.Producto;
import com.sena.inventario.repository.CategoriaRepository;
import com.sena.inventario.repository.ProductoRepository;
import com.sena.inventario.service.ProductoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Pruebas unitarias para ProductoService.
 *
 * @author SENA Aprendiz
 * @version 1.0.0
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas unitarias - ProductoService")
class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @Mock
    private CategoriaRepository categoriaRepository;

    @InjectMocks
    private ProductoService productoService;

    private Producto productoEjemplo;
    private Categoria categoriaEjemplo;

    @BeforeEach
    void setUp() {
        categoriaEjemplo = Categoria.builder()
                .id(1L)
                .nombre("Electrónica")
                .activa(true)
                .fechaCreacion(LocalDateTime.now())
                .build();

        productoEjemplo = Producto.builder()
                .id(1L)
                .nombre("Laptop Dell")
                .sku("ELEC-001")
                .precio(new BigDecimal("2500000.00"))
                .stock(10)
                .stockMinimo(3)
                .activo(true)
                .categoria(categoriaEjemplo)
                .fechaCreacion(LocalDateTime.now())
                .fechaActualizacion(LocalDateTime.now())
                .build();
    }

    // ===================== OBTENER POR ID =====================

    @Test
    @DisplayName("Debe retornar producto existente por ID")
    void obtenerPorId_existe_retornaProducto() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(productoEjemplo));

        ProductoDTO.Response resultado = productoService.obtenerPorId(1L);

        assertThat(resultado.getId()).isEqualTo(1L);
        assertThat(resultado.getSku()).isEqualTo("ELEC-001");
        assertThat(resultado.getStockBajo()).isFalse(); // stock 10 > mínimo 3
    }

    @Test
    @DisplayName("Debe lanzar excepción para producto inexistente")
    void obtenerPorId_noExiste_lanzaExcepcion() {
        when(productoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productoService.obtenerPorId(99L))
                .isInstanceOf(RecursoNoEncontradoException.class);
    }

    // ===================== CREAR =====================

    @Test
    @DisplayName("Debe crear producto con SKU único")
    void crear_skuNuevo_creaCorrectamente() {
        ProductoDTO.Request request = ProductoDTO.Request.builder()
                .nombre("Laptop Dell")
                .sku("ELEC-001")
                .precio(new BigDecimal("2500000.00"))
                .stock(10)
                .categoriaId(1L)
                .build();

        when(productoRepository.existsBySku("ELEC-001")).thenReturn(false);
        when(categoriaRepository.findById(1L)).thenReturn(Optional.of(categoriaEjemplo));
        when(productoRepository.save(any(Producto.class))).thenReturn(productoEjemplo);

        ProductoDTO.Response resultado = productoService.crear(request);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getSku()).isEqualTo("ELEC-001");
        verify(productoRepository).save(any(Producto.class));
    }

    @Test
    @DisplayName("Debe lanzar NegocioException si el SKU ya existe")
    void crear_skuDuplicado_lanzaExcepcion() {
        ProductoDTO.Request request = ProductoDTO.Request.builder()
                .sku("ELEC-001")
                .categoriaId(1L)
                .build();

        when(productoRepository.existsBySku("ELEC-001")).thenReturn(true);

        assertThatThrownBy(() -> productoService.crear(request))
                .isInstanceOf(NegocioException.class)
                .hasMessageContaining("ELEC-001");

        verify(productoRepository, never()).save(any());
    }

    // ===================== ACTUALIZAR STOCK =====================

    @Test
    @DisplayName("Debe registrar entrada de stock correctamente")
    void actualizarStock_entrada_incrementaStock() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(productoEjemplo));
        when(productoRepository.save(any(Producto.class))).thenReturn(productoEjemplo);

        ProductoDTO.ActualizarStock movimiento = new ProductoDTO.ActualizarStock(5, "ENTRADA");
        productoService.actualizarStock(1L, movimiento);

        assertThat(productoEjemplo.getStock()).isEqualTo(15); // 10 + 5
        verify(productoRepository).save(productoEjemplo);
    }

    @Test
    @DisplayName("Debe registrar salida de stock correctamente")
    void actualizarStock_salida_decrementaStock() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(productoEjemplo));
        when(productoRepository.save(any(Producto.class))).thenReturn(productoEjemplo);

        ProductoDTO.ActualizarStock movimiento = new ProductoDTO.ActualizarStock(3, "SALIDA");
        productoService.actualizarStock(1L, movimiento);

        assertThat(productoEjemplo.getStock()).isEqualTo(7); // 10 - 3
    }

    @Test
    @DisplayName("Debe lanzar NegocioException si stock insuficiente para salida")
    void actualizarStock_salidaSinStock_lanzaExcepcion() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(productoEjemplo));

        ProductoDTO.ActualizarStock movimiento = new ProductoDTO.ActualizarStock(50, "SALIDA");

        assertThatThrownBy(() -> productoService.actualizarStock(1L, movimiento))
                .isInstanceOf(NegocioException.class)
                .hasMessageContaining("insuficiente");
    }

    // ===================== STOCK BAJO =====================

    @Test
    @DisplayName("Producto con stock <= stockMinimo debe reportar stock bajo")
    void tieneStockBajo_stockCritico_retornaTrue() {
        productoEjemplo.setStock(2); // stock 2 <= mínimo 3
        assertThat(productoEjemplo.tieneStockBajo()).isTrue();
    }

    @Test
    @DisplayName("Producto con stock suficiente no debe reportar stock bajo")
    void tieneStockBajo_stockSuficiente_retornaFalse() {
        productoEjemplo.setStock(10); // stock 10 > mínimo 3
        assertThat(productoEjemplo.tieneStockBajo()).isFalse();
    }

    // ===================== ELIMINAR =====================

    @Test
    @DisplayName("Eliminar producto debe desactivarlo (eliminación lógica)")
    void eliminar_productoExiste_desactivaProducto() {
        when(productoRepository.findById(1L)).thenReturn(Optional.of(productoEjemplo));
        when(productoRepository.save(any())).thenReturn(productoEjemplo);

        productoService.eliminar(1L);

        assertThat(productoEjemplo.getActivo()).isFalse();
        verify(productoRepository).save(productoEjemplo);
    }
}
