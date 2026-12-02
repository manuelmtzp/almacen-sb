package com.almacen.dto;

import jakarta.validation.constraints.*;
import com.almacen.entity.Movimiento.Tipo;

public class MovimientoRequest {
    @NotNull
    @Min(1)
    private Long productoId;
    @NotNull
    private Tipo tipo;
    @NotNull
    @Min(1)
    private Integer cantidad;
    private String motivo;

    // Getters y Setters
    public Long getProductoId() { return productoId; }
    public void setProductoId(Long productoId) { this.productoId = productoId; }
    public Tipo getTipo() { return tipo; }
    public void setTipo(Tipo tipo) { this.tipo = tipo; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
}   