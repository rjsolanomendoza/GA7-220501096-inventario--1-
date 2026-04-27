package com.sena.inventario.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTOs para transferencia de datos de Producto.
 * @author SENA Aprendiz
 * @version 1.0.0
 */
public class ProductoDTO {

    public static class Request {
        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 2, max = 150)
        private String nombre;

        @Size(max = 500)
        private String descripcion;

        @NotBlank(message = "El SKU es obligatorio")
        @Pattern(regexp = "^[A-Z0-9\\-]{3,20}$", message = "SKU inválido (ej: PROD-001)")
        private String sku;

        @NotNull(message = "El precio es obligatorio")
        @DecimalMin(value = "0.0", inclusive = false)
        private BigDecimal precio;

        @NotNull(message = "El stock es obligatorio")
        @Min(0)
        private Integer stock;

        @Min(0)
        private Integer stockMinimo;

        @NotNull(message = "El ID de categoría es obligatorio")
        private Long categoriaId;

        private Boolean activo;

        public Request() {}

        public static Builder builder() { return new Builder(); }
        public static class Builder {
            private String nombre, descripcion, sku;
            private BigDecimal precio;
            private Integer stock, stockMinimo;
            private Long categoriaId;
            private Boolean activo;

            public Builder nombre(String v)       { this.nombre = v; return this; }
            public Builder descripcion(String v)  { this.descripcion = v; return this; }
            public Builder sku(String v)          { this.sku = v; return this; }
            public Builder precio(BigDecimal v)   { this.precio = v; return this; }
            public Builder stock(Integer v)       { this.stock = v; return this; }
            public Builder stockMinimo(Integer v) { this.stockMinimo = v; return this; }
            public Builder categoriaId(Long v)    { this.categoriaId = v; return this; }
            public Builder activo(Boolean v)      { this.activo = v; return this; }

            public Request build() {
                Request r = new Request();
                r.nombre = nombre; r.descripcion = descripcion; r.sku = sku;
                r.precio = precio; r.stock = stock; r.stockMinimo = stockMinimo;
                r.categoriaId = categoriaId; r.activo = activo;
                return r;
            }
        }

        public String getNombre()                { return nombre; }
        public void setNombre(String v)          { this.nombre = v; }
        public String getDescripcion()           { return descripcion; }
        public void setDescripcion(String v)     { this.descripcion = v; }
        public String getSku()                   { return sku; }
        public void setSku(String v)             { this.sku = v; }
        public BigDecimal getPrecio()            { return precio; }
        public void setPrecio(BigDecimal v)      { this.precio = v; }
        public Integer getStock()                { return stock; }
        public void setStock(Integer v)          { this.stock = v; }
        public Integer getStockMinimo()          { return stockMinimo; }
        public void setStockMinimo(Integer v)    { this.stockMinimo = v; }
        public Long getCategoriaId()             { return categoriaId; }
        public void setCategoriaId(Long v)       { this.categoriaId = v; }
        public Boolean getActivo()               { return activo; }
        public void setActivo(Boolean v)         { this.activo = v; }
    }

    public static class Response {
        private Long id;
        private String nombre, descripcion, sku, categoriaNombre;
        private BigDecimal precio;
        private Integer stock, stockMinimo;
        private Boolean activo, stockBajo;
        private Long categoriaId;
        private LocalDateTime fechaCreacion, fechaActualizacion;

        public Response() {}

        public static Builder builder() { return new Builder(); }
        public static class Builder {
            private Long id, categoriaId;
            private String nombre, descripcion, sku, categoriaNombre;
            private BigDecimal precio;
            private Integer stock, stockMinimo;
            private Boolean activo, stockBajo;
            private LocalDateTime fechaCreacion, fechaActualizacion;

            public Builder id(Long v)                        { this.id = v; return this; }
            public Builder nombre(String v)                  { this.nombre = v; return this; }
            public Builder descripcion(String v)             { this.descripcion = v; return this; }
            public Builder sku(String v)                     { this.sku = v; return this; }
            public Builder precio(BigDecimal v)              { this.precio = v; return this; }
            public Builder stock(Integer v)                  { this.stock = v; return this; }
            public Builder stockMinimo(Integer v)            { this.stockMinimo = v; return this; }
            public Builder activo(Boolean v)                 { this.activo = v; return this; }
            public Builder stockBajo(Boolean v)              { this.stockBajo = v; return this; }
            public Builder categoriaId(Long v)               { this.categoriaId = v; return this; }
            public Builder categoriaNombre(String v)         { this.categoriaNombre = v; return this; }
            public Builder fechaCreacion(LocalDateTime v)    { this.fechaCreacion = v; return this; }
            public Builder fechaActualizacion(LocalDateTime v){ this.fechaActualizacion = v; return this; }

            public Response build() {
                Response r = new Response();
                r.id = id; r.nombre = nombre; r.descripcion = descripcion; r.sku = sku;
                r.precio = precio; r.stock = stock; r.stockMinimo = stockMinimo;
                r.activo = activo; r.stockBajo = stockBajo; r.categoriaId = categoriaId;
                r.categoriaNombre = categoriaNombre; r.fechaCreacion = fechaCreacion;
                r.fechaActualizacion = fechaActualizacion;
                return r;
            }
        }

        public Long getId()                               { return id; }
        public void setId(Long id)                        { this.id = id; }
        public String getNombre()                         { return nombre; }
        public void setNombre(String v)                   { this.nombre = v; }
        public String getDescripcion()                    { return descripcion; }
        public void setDescripcion(String v)              { this.descripcion = v; }
        public String getSku()                            { return sku; }
        public void setSku(String v)                      { this.sku = v; }
        public BigDecimal getPrecio()                     { return precio; }
        public void setPrecio(BigDecimal v)               { this.precio = v; }
        public Integer getStock()                         { return stock; }
        public void setStock(Integer v)                   { this.stock = v; }
        public Integer getStockMinimo()                   { return stockMinimo; }
        public void setStockMinimo(Integer v)             { this.stockMinimo = v; }
        public Boolean getActivo()                        { return activo; }
        public void setActivo(Boolean v)                  { this.activo = v; }
        public Boolean getStockBajo()                     { return stockBajo; }
        public void setStockBajo(Boolean v)               { this.stockBajo = v; }
        public Long getCategoriaId()                      { return categoriaId; }
        public void setCategoriaId(Long v)                { this.categoriaId = v; }
        public String getCategoriaNombre()                { return categoriaNombre; }
        public void setCategoriaNombre(String v)          { this.categoriaNombre = v; }
        public LocalDateTime getFechaCreacion()           { return fechaCreacion; }
        public void setFechaCreacion(LocalDateTime f)     { this.fechaCreacion = f; }
        public LocalDateTime getFechaActualizacion()      { return fechaActualizacion; }
        public void setFechaActualizacion(LocalDateTime f){ this.fechaActualizacion = f; }
    }

    public static class ActualizarStock {
        @NotNull(message = "La cantidad es obligatoria")
        private Integer cantidad;

        @NotBlank(message = "El tipo de movimiento es obligatorio")
        @Pattern(regexp = "ENTRADA|SALIDA", message = "Tipo debe ser ENTRADA o SALIDA")
        private String tipo;

        public ActualizarStock() {}
        public ActualizarStock(Integer cantidad, String tipo) {
            this.cantidad = cantidad;
            this.tipo = tipo;
        }

        public Integer getCantidad()         { return cantidad; }
        public void setCantidad(Integer v)   { this.cantidad = v; }
        public String getTipo()              { return tipo; }
        public void setTipo(String v)        { this.tipo = v; }
    }
}
