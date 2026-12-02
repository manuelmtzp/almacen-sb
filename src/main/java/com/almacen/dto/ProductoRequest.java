package com.almacen.dto;

import jakarta.validation.constraints.*;

public class ProductoRequest {
    @NotBlank
    private String nombre;
    @NotBlank
    private String sku;
    private String categoria;
    @NotNull
    @Min(0)
    private Integer cantidad;
    private String ubicacion;

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
}   