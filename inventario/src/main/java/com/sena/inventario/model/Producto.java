package com.sena.inventario.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Entidad Producto.
 * @author SENA Aprendiz
 * @version 1.0.0
 */
@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(min = 2, max = 150)
    @Column(name = "nombre", nullable = false, length = 150)
    private String nombre;

    @Size(max = 500)
    @Column(name = "descripcion", length = 500)
    private String descripcion;

    @NotBlank(message = "El código SKU es obligatorio")
    @Pattern(regexp = "^[A-Z0-9\\-]{3,20}$", message = "SKU debe ser alfanumérico en mayúsculas (ej: PROD-001)")
    @Column(name = "sku", nullable = false, unique = true, length = 20)
    private String sku;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false)
    @Digits(integer = 10, fraction = 2)
    @Column(name = "precio", nullable = false, precision = 12, scale = 2)
    private BigDecimal precio;

    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0)
    @Column(name = "stock", nullable = false)
    private Integer stock;

    @Min(value = 0)
    @Column(name = "stock_minimo")
    private Integer stockMinimo = 5;

    @Column(name = "activo", nullable = false)
    private Boolean activo = true;

    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id", nullable = false)
    @NotNull(message = "La categoría es obligatoria")
    private Categoria categoria;

    public Producto() {}

    @PrePersist
    protected void onCreate() {
        this.fechaCreacion = LocalDateTime.now();
        this.fechaActualizacion = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.fechaActualizacion = LocalDateTime.now();
    }

    public boolean tieneStockBajo() {
        return this.stock <= this.stockMinimo;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String nombre;
        private String descripcion;
        private String sku;
        private BigDecimal precio;
        private Integer stock;
        private Integer stockMinimo = 5;
        private Boolean activo = true;
        private Categoria categoria;
        private LocalDateTime fechaCreacion;
        private LocalDateTime fechaActualizacion;

        public Builder id(Long v)                          { this.id = v; return this; }
        public Builder nombre(String v)                    { this.nombre = v; return this; }
        public Builder descripcion(String v)               { this.descripcion = v; return this; }
        public Builder sku(String v)                       { this.sku = v; return this; }
        public Builder precio(BigDecimal v)                { this.precio = v; return this; }
        public Builder stock(Integer v)                    { this.stock = v; return this; }
        public Builder stockMinimo(Integer v)              { this.stockMinimo = v; return this; }
        public Builder activo(Boolean v)                   { this.activo = v; return this; }
        public Builder categoria(Categoria v)              { this.categoria = v; return this; }
        public Builder fechaCreacion(LocalDateTime v)      { this.fechaCreacion = v; return this; }
        public Builder fechaActualizacion(LocalDateTime v) { this.fechaActualizacion = v; return this; }

        public Producto build() {
            Producto p = new Producto();
            p.id = this.id;
            p.nombre = this.nombre;
            p.descripcion = this.descripcion;
            p.sku = this.sku;
            p.precio = this.precio;
            p.stock = this.stock;
            p.stockMinimo = this.stockMinimo;
            p.activo = this.activo;
            p.categoria = this.categoria;
            p.fechaCreacion = this.fechaCreacion;
            p.fechaActualizacion = this.fechaActualizacion;
            return p;
        }
    }

    public Long getId()                               { return id; }
    public void setId(Long id)                        { this.id = id; }
    public String getNombre()                         { return nombre; }
    public void setNombre(String nombre)              { this.nombre = nombre; }
    public String getDescripcion()                    { return descripcion; }
    public void setDescripcion(String descripcion)    { this.descripcion = descripcion; }
    public String getSku()                            { return sku; }
    public void setSku(String sku)                    { this.sku = sku; }
    public BigDecimal getPrecio()                     { return precio; }
    public void setPrecio(BigDecimal precio)          { this.precio = precio; }
    public Integer getStock()                         { return stock; }
    public void setStock(Integer stock)               { this.stock = stock; }
    public Integer getStockMinimo()                   { return stockMinimo; }
    public void setStockMinimo(Integer stockMinimo)   { this.stockMinimo = stockMinimo; }
    public Boolean getActivo()                        { return activo; }
    public void setActivo(Boolean activo)             { this.activo = activo; }
    public LocalDateTime getFechaCreacion()           { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime f)     { this.fechaCreacion = f; }
    public LocalDateTime getFechaActualizacion()      { return fechaActualizacion; }
    public void setFechaActualizacion(LocalDateTime f){ this.fechaActualizacion = f; }
    public Categoria getCategoria()                   { return categoria; }
    public void setCategoria(Categoria categoria)     { this.categoria = categoria; }
}
