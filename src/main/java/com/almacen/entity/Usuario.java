package com.almacen.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "username", nullable = false, length = 50)
    private String username;

    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;

    @Column(name = "pclave", nullable = false, length = 255)
    private String pclave;

    @Column(name = "activo")
    private Boolean activo;

    @Column(name = "fbaja")
    private LocalDate fechaBaja;

    protected Usuario() {
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPclave() {
        return pclave;
    }

    public void setPclave(String pclave) {
        this.pclave = pclave;
    }

    public Boolean getActivo() {
        return activo;
    }

    public LocalDate getFechaBaja() {
        return fechaBaja;
    }
}
