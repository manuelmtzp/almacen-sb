package com.almacen.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

public class ClienteRequest {

    @NotBlank
    @Size(max = 200)
    private String nombre;

    @NotBlank
    @Size(max = 50)
    private String aliasName;

    @NotBlank
    @Size(max = 17)
    private String rfc;

    @Valid
    private List<DireccionRequest> direcciones;

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getAliasName() { return aliasName; }
    public void setAliasName(String aliasName) { this.aliasName = aliasName; }
    public String getRfc() { return rfc; }
    public void setRfc(String rfc) { this.rfc = rfc; }
    public List<DireccionRequest> getDirecciones() { return direcciones; }
    public void setDirecciones(List<DireccionRequest> direcciones) { this.direcciones = direcciones; }
}
