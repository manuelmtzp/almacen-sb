package com.almacen.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 200)
    @Column(name = "nombre", nullable = false, length = 200)
    private String nombre;

    @NotBlank
    @Size(max = 50)
    @Column(name = "aliasname", unique = true, nullable = false, length = 50)
    private String aliasName;

    @NotBlank
    @Size(max = 17)
    @Column(name = "rfc", nullable = false, length = 17)
    private String rfc;

    @Column(name = "falta")
    private LocalDateTime fAlta;
    
    @Column(name = "fbaja")
    private LocalDateTime fBaja;

    @Column(name = "activo", nullable = false)
    private boolean activo = true;
    
    @Column(name = "fecha_actualizacion", nullable = false)
    private LocalDateTime fechaActualizacion;

    // Constructor vacío requerido por JPA
    public Cliente() {}

    public Cliente(String nombre, String aliasName, String rfc) {
        this.nombre = nombre;
        this.aliasName = aliasName;
        this.rfc = rfc;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getAliasName() { return aliasName; }
    public void setAliasName(String aliasName) { this.aliasName = aliasName; }
    public String getRfc() { return rfc; }
    public void setRfc(String rfc) { this.rfc = rfc; }
    public LocalDateTime getFAlta() { return fAlta; }
    public void setFAlta(LocalDateTime fAlta) { this.fAlta = fAlta; }
    public LocalDateTime getFBaja() { return fBaja; }
    public void setFBaja(LocalDateTime fBaja) { this.fBaja = fBaja; }
    public LocalDateTime getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(LocalDateTime fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    // Ciclo de vida del Bean: se ejecuta antes de persistir
    @PrePersist
    public void prePersist() {
        LocalDateTime ahora = LocalDateTime.now();
        if (this.fAlta == null) {
            this.fAlta = ahora;
        }
        this.fechaActualizacion = ahora;
    }   

    @PreUpdate
    public void preUpdate() {
        this.fechaActualizacion = LocalDateTime.now();
    }
}   