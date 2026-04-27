package com.sena.inventario.config;

import com.sena.inventario.model.Categoria;
import com.sena.inventario.model.Producto;
import com.sena.inventario.repository.CategoriaRepository;
import com.sena.inventario.repository.ProductoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Inicializador de datos de prueba.
 * @author SENA Aprendiz
 * @version 1.0.0
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;

    public DataInitializer(CategoriaRepository categoriaRepository,
                           ProductoRepository productoRepository) {
        this.categoriaRepository = categoriaRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    public void run(String... args) {
        log.info("=== Inicializando datos de prueba ===");

        Categoria electronica = categoriaRepository.save(
                Categoria.builder().nombre("Electrónica")
                        .descripcion("Equipos y dispositivos electrónicos").activa(true).build());

        Categoria oficina = categoriaRepository.save(
                Categoria.builder().nombre("Oficina")
                        .descripcion("Artículos y suministros de oficina").activa(true).build());

        Categoria herramientas = categoriaRepository.save(
                Categoria.builder().nombre("Herramientas")
                        .descripcion("Herramientas manuales y eléctricas").activa(true).build());

        productoRepository.save(Producto.builder()
                .nombre("Laptop Dell Inspiron 15").descripcion("Intel Core i5, 8GB RAM, 512GB SSD")
                .sku("ELEC-001").precio(new BigDecimal("2500000.00"))
                .stock(10).stockMinimo(3).activo(true).categoria(electronica).build());

        productoRepository.save(Producto.builder()
                .nombre("Monitor Samsung 24\"").descripcion("Full HD 1920x1080, 75Hz, HDMI")
                .sku("ELEC-002").precio(new BigDecimal("850000.00"))
                .stock(2).stockMinimo(5).activo(true).categoria(electronica).build());

        productoRepository.save(Producto.builder()
                .nombre("Teclado Mecánico Logitech").descripcion("USB, retroiluminado RGB")
                .sku("ELEC-003").precio(new BigDecimal("320000.00"))
                .stock(15).stockMinimo(5).activo(true).categoria(electronica).build());

        productoRepository.save(Producto.builder()
                .nombre("Resma Papel Bond A4").descripcion("500 hojas, 75g/m2")
                .sku("OFIC-001").precio(new BigDecimal("18000.00"))
                .stock(100).stockMinimo(20).activo(true).categoria(oficina).build());

        productoRepository.save(Producto.builder()
                .nombre("Bolígrafos BIC x12").descripcion("Caja 12 bolígrafos azules")
                .sku("OFIC-002").precio(new BigDecimal("12000.00"))
                .stock(3).stockMinimo(10).activo(true).categoria(oficina).build());

        productoRepository.save(Producto.builder()
                .nombre("Taladro Bosch GSB 13").descripcion("Taladro percutor 650W con maletín")
                .sku("HERR-001").precio(new BigDecimal("280000.00"))
                .stock(8).stockMinimo(3).activo(true).categoria(herramientas).build());

        productoRepository.save(Producto.builder()
                .nombre("Set Destornilladores x6").descripcion("6 destornilladores planos y estrella")
                .sku("HERR-002").precio(new BigDecimal("45000.00"))
                .stock(20).stockMinimo(5).activo(true).categoria(herramientas).build());

        log.info("=== Datos cargados: {} categorías, {} productos ===",
                categoriaRepository.count(), productoRepository.count());
    }
}
