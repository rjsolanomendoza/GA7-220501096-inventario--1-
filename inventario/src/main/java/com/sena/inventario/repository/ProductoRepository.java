package com.sena.inventario.repository;

import com.sena.inventario.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Producto.
 *
 * @author SENA Aprendiz
 * @version 1.0.0
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    Optional<Producto> findBySku(String sku);

    boolean existsBySku(String sku);

    List<Producto> findByActivoTrue();

    List<Producto> findByCategoriaId(Long categoriaId);

    List<Producto> findByNombreContainingIgnoreCase(String nombre);

    List<Producto> findByPrecioBetween(BigDecimal precioMin, BigDecimal precioMax);

    /**
     * Obtiene productos con stock bajo (stock <= stockMinimo).
     *
     * @return Lista de productos con stock crítico
     */
    @Query("SELECT p FROM Producto p WHERE p.stock <= p.stockMinimo AND p.activo = true")
    List<Producto> findProductosConStockBajo();

    /**
     * Busca productos por categoría y nombre (búsqueda combinada).
     *
     * @param categoriaId ID de categoría (opcional)
     * @param nombre      Fragmento de nombre (opcional)
     * @return Lista de productos que cumplen los filtros
     */
    @Query("SELECT p FROM Producto p WHERE " +
           "(:categoriaId IS NULL OR p.categoria.id = :categoriaId) AND " +
           "(:nombre IS NULL OR LOWER(p.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))) AND " +
           "p.activo = true")
    List<Producto> buscarConFiltros(@Param("categoriaId") Long categoriaId,
                                    @Param("nombre") String nombre);

    /**
     * Calcula el valor total del inventario (precio * stock de todos los productos activos).
     *
     * @return Valor total del inventario
     */
    @Query("SELECT SUM(p.precio * p.stock) FROM Producto p WHERE p.activo = true")
    BigDecimal calcularValorTotalInventario();
}
