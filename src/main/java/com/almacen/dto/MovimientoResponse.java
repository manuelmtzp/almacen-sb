package com.almacen.dto;

import com.almacen.entity.Movimiento;
import java.time.LocalDateTime;

public class MovimientoResponse {
    private Long id;
    private Long productoId;
    private String productoNombre;
    private String productoSku;
    private Movimiento.Tipo tipo;
    private Integer cantidad;
    private String motivo;
    private LocalDateTime fecha;

    public MovimientoResponse(Long id, Long productoId, String productoNombre, String productoSku,
                              Movimiento.Tipo tipo, Integer cantidad, String motivo, LocalDateTime fecha) {
        this.id = id;
        this.productoId = productoId;
        this.productoNombre = productoNombre;
        this.productoSku = productoSku;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.motivo = motivo;
        this.fecha = fecha;
    }

    public Long getId() { return id; }
    public Long getProductoId() { return productoId; }
    public String getProductoNombre() { return productoNombre; }
    public String getProductoSku() { return productoSku; }
    public Movimiento.Tipo getTipo() { return tipo; }
    public Integer getCantidad() { return cantidad; }
    public String getMotivo() { return motivo; }
    public LocalDateTime getFecha() { return fecha; }
}
