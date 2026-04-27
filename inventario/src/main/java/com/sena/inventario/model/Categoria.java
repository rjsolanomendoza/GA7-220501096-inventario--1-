package com.sena.inventario.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Entidad Categoria.
 * @author SENA Aprendiz
 * @version 1.0.0
 */
@Entity
@Table(name = "categorias")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre de la categoría es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    @Column(name = "nombre", nullable = false, unique = true, length = 100)
    private String nombre;

    @Size(max = 255)
    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "activa", nullable = false)
    private Boolean activa = true;

    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Producto> productos = new ArrayList<>();

    public Categoria() {}

    @PrePersist
    protected void onCreate() {
        this.fechaCreacion = LocalDateTime.now();
        this.fechaActualizacion = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.fechaActualizacion = LocalDateTime.now();
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String nombre;
        private String descripcion;
        private Boolean activa = true;
        private LocalDateTime fechaCreacion;
        private LocalDateTime fechaActualizacion;

        public Builder id(Long id)                           { this.id = id; return this; }
        public Builder nombre(String v)                      { this.nombre = v; return this; }
        public Builder descripcion(String v)                 { this.descripcion = v; return this; }
        public Builder activa(Boolean v)                     { this.activa = v; return this; }
        public Builder fechaCreacion(LocalDateTime v)        { this.fechaCreacion = v; return this; }
        public Builder fechaActualizacion(LocalDateTime v)   { this.fechaActualizacion = v; return this; }

        public Categoria build() {
            Categoria c = new Categoria();
            c.id = this.id;
            c.nombre = this.nombre;
            c.descripcion = this.descripcion;
            c.activa = this.activa;
            c.fechaCreacion = this.fechaCreacion;
            c.fechaActualizacion = this.fechaActualizacion;
            return c;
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
    public LocalDateTime getFechaCreacion()           { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime f)     { this.fechaCreacion = f; }
    public LocalDateTime getFechaActualizacion()      { return fechaActualizacion; }
    public void setFechaActualizacion(LocalDateTime f){ this.fechaActualizacion = f; }
    public List<Producto> getProductos()              { return productos; }
    public void setProductos(List<Producto> p)        { this.productos = p; }
}
