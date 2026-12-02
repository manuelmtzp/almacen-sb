package com.almacen.dto;

import java.time.LocalDateTime;

public class ClienteResponse {

    private final Long id;
    private final String nombre;
    private final String aliasName;
    private final String rfc;
    private final LocalDateTime fechaAlta;
    private final LocalDateTime fechaBaja;
    private final boolean activo;
    private final LocalDateTime fechaActualizacion;

    public ClienteResponse(Long id, String nombre, String aliasName, String rfc,
                           LocalDateTime fechaAlta, LocalDateTime fechaBaja, boolean activo,
                           LocalDateTime fechaActualizacion) {
        this.id = id;
        this.nombre = nombre;
        this.aliasName = aliasName;
        this.rfc = rfc;
        this.fechaAlta = fechaAlta;
        this.fechaBaja = fechaBaja;
        this.activo = activo;
        this.fechaActualizacion = fechaActualizacion;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getAliasName() { return aliasName; }
    public String getRfc() { return rfc; }
    public LocalDateTime getFechaAlta() { return fechaAlta; }
    public LocalDateTime getFechaBaja() { return fechaBaja; }
    public boolean isActivo() { return activo; }
    public LocalDateTime getFechaActualizacion() { return fechaActualizacion; }
}
