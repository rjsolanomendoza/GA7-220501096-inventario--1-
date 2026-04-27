package com.sena.inventario.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * DTOs para transferencia de datos de Categoria.
 * @author SENA Aprendiz
 * @version 1.0.0
 */
public class CategoriaDTO {

    public static class Request {
        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 2, max = 100)
        private String nombre;

        @Size(max = 255)
        private String descripcion;

        private Boolean activa;

        public Request() {}
        public Request(String nombre, String descripcion, Boolean activa) {
            this.nombre = nombre;
            this.descripcion = descripcion;
            this.activa = activa;
        }

        public static Builder builder() { return new Builder(); }
        public static class Builder {
            private String nombre;
            private String descripcion;
            private Boolean activa;
            public Builder nombre(String v)      { this.nombre = v; return this; }
            public Builder descripcion(String v) { this.descripcion = v; return this; }
            public Builder activa(Boolean v)     { this.activa = v; return this; }
            public Request build() { return new Request(nombre, descripcion, activa); }
        }

        public String getNombre()                { return nombre; }
        public void setNombre(String nombre)     { this.nombre = nombre; }
        public String getDescripcion()           { return descripcion; }
        public void setDescripcion(String d)     { this.descripcion = d; }
        public Boolean getActiva()               { return activa; }
        public void setActiva(Boolean activa)    { this.activa = activa; }
    }

    public static class Response {
        private Long id;
        private String nombre;
        private String descripcion;
        private Boolean activa;
        private Integer totalProductos;
        private LocalDateTime fechaCreacion;
        private LocalDateTime fechaActualizacion;

        public Response() {}

        public static Builder builder() { return new Builder(); }
        public static class Builder {
            private Long id;
            private String nombre;
            private String descripcion;
            private Boolean activa;
            private Integer totalProductos;
            private LocalDateTime fechaCreacion;
            private LocalDateTime fechaActualizacion;

            public Builder id(Long v)                        { this.id = v; return this; }
            public Builder nombre(String v)                  { this.nombre = v; return this; }
            public Builder descripcion(String v)             { this.descripcion = v; return this; }
            public Builder activa(Boolean v)                 { this.activa = v; return this; }
            public Builder totalProductos(Integer v)         { this.totalProductos = v; return this; }
            public Builder fechaCreacion(LocalDateTime v)    { this.fechaCreacion = v; return this; }
            public Builder fechaActualizacion(LocalDateTime v){ this.fechaActualizacion = v; return this; }

            public Response build() {
                Response r = new Response();
                r.id = id; r.nombre = nombre; r.descripcion = descripcion;
                r.activa = activa; r.totalProductos = totalProductos;
                r.fechaCreacion = fechaCreacion; r.fechaActualizacion = fechaActualizacion;
                return r;
            }
        }

        public Long getId()                               { return id; }
        public void setId(Long id)                        { this.id = id; }
        public String getNombre()                         { return nombre; }
        public void setNombre(String nombre)              { this.nombre = nombre; }
        public String getDescripcion()                    { return descripcion; }
        public void setDescripcion(String descripcion)    { this.descripcion = descripcion; }
        public Boolean getActiva()                        { return activa; }
        public void setActiva(Boolean activa)             { this.activa = activa; }
        public Integer getTotalProductos()                { return totalProductos; }
        public void setTotalProductos(Integer v)          { this.totalProductos = v; }
        public LocalDateTime getFechaCreacion()           { return fechaCreacion; }
        public void setFechaCreacion(LocalDateTime f)     { this.fechaCreacion = f; }
        public LocalDateTime getFechaActualizacion()      { return fechaActualizacion; }
        public void setFechaActualizacion(LocalDateTime f){ this.fechaActualizacion = f; }
    }
}
