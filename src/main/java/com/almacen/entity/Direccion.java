package com.almacen.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "direcciones")
public class Direccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    @Column(name = "dcalle", nullable = false, length = 100)
    private String dCalle;

    @NotBlank
    @Size(max = 50)
    @Column(name = "dnumero", nullable = false, length = 50)
    private String dNumero;

    @NotBlank
    @Size(max = 100)
    @Column(name = "dcolonia", nullable = false, length = 100)
    private String dColonia;

    @NotBlank
    @Size(max = 100)
    @Column(name = "dciudad", nullable = false, length = 100)
    private String dCiudad;

    @NotBlank
    @Size(max = 80)
    @Column(name = "dpais", nullable = false, length = 80)
    private String dPais;

    @NotBlank
    @Size(max = 100)
    @Column(name = "destado", nullable = false, length = 100)
    private String dEstado;
    
    // Constructor vacío requerido por JPA
    public Direccion() {}

    public Direccion(String dCalle, String dNumero, String dColonia, String dCiudad,
                    String dPais, String dEstado) {
        this.dCalle = dCalle;
        this.dNumero = dNumero;
        this.dColonia = dColonia;
        this.dCiudad = dCiudad;
        this.dPais = dPais;
        this.dEstado = dEstado;
    }

    // Getters y setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getCalle() {
        return dCalle;
    }
    public void setCalle(String dCalle) {
        this.dCalle = dCalle;
    }
    public String getNumero() {
        return dNumero;
    }
    public void setNumero(String dNumero) {
        this.dNumero = dNumero; 
    }
    public String getColonia() {
        return dColonia;
    }
    public void setColonia(String dColonia) {
        this.dColonia = dColonia;
    }
    public String getCiudad() {
        return dCiudad;
    }
    public void setCiudad(String dCiudad) {
        this.dCiudad = dCiudad;
    }
    public String getPais() {
        return dPais;
    }
    public void setPais(String dPais) {
        this.dPais = dPais;
    }
    public String getEstado() {
        return dEstado;
    }
    public void setEstado(String dEstado) {
        this.dEstado = dEstado;
    }
}   
