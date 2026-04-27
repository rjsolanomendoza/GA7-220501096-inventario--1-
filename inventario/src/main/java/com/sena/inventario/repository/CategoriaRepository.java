package com.sena.inventario.repository;

import com.sena.inventario.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Categoria.
 *
 * Extiende JpaRepository para operaciones CRUD estándar.
 * Métodos de consulta derivados del nombre de método (AA2).
 *
 * @author SENA Aprendiz
 * @version 1.0.0
 */
@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    /**
     * Busca una categoría por su nombre exacto.
     *
     * @param nombre Nombre de la categoría
     * @return Optional con la categoría si existe
     */
    Optional<Categoria> findByNombre(String nombre);

    /**
     * Verifica si ya existe una categoría con ese nombre.
     *
     * @param nombre Nombre a verificar
     * @return true si ya existe
     */
    boolean existsByNombre(String nombre);

    /**
     * Obtiene todas las categorías activas.
     *
     * @return Lista de categorías activas
     */
    List<Categoria> findByActivaTrue();

    /**
     * Busca categorías cuyo nombre contenga el texto dado (sin importar mayúsculas).
     *
     * @param nombre Texto a buscar
     * @return Lista de categorías que coinciden
     */
    List<Categoria> findByNombreContainingIgnoreCase(String nombre);

    /**
     * Cuenta los productos de una categoría.
     *
     * @param categoriaId ID de la categoría
     * @return Número de productos
     */
    @Query("SELECT COUNT(p) FROM Producto p WHERE p.categoria.id = :categoriaId")
    Long contarProductosPorCategoria(Long categoriaId);
}
