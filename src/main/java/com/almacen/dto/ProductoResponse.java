package com.almacen.dto;

public class ProductoResponse {
    private Long id;
    private String nombre;
    private String sku;
    private String categoria;
    private Integer cantidad;
    private String ubicacion;

    public ProductoResponse(Long id, String nombre, String sku, String categoria, Integer cantidad, String ubicacion) {
        this.id = id;
        this.nombre = nombre;
        this.sku = sku;
        this.categoria = categoria;
        this.cantidad = cantidad;
        this.ubicacion = ubicacion;
    }

    // Getters
    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getSku() { return sku; }
    public String getCategoria() { return categoria; }
    public Integer getCantidad() { return cantidad; }
    public String getUbicacion() { return ubicacion; }
}   