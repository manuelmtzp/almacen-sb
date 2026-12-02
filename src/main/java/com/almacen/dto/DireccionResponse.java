package com.almacen.dto;

public class DireccionResponse {

    private final Long id;
    private final String calle;
    private final String numero;
    private final String colonia;
    private final String ciudad;
    private final String pais;
    private final String estado;

    public DireccionResponse(Long id, String calle, String numero, String colonia,
                             String ciudad, String pais, String estado) {
        this.id = id;
        this.calle = calle;
        this.numero = numero;
        this.colonia = colonia;
        this.ciudad = ciudad;
        this.pais = pais;
        this.estado = estado;
    }

    public Long getId() { return id; }
    public String getCalle() { return calle; }
    public String getNumero() { return numero; }
    public String getColonia() { return colonia; }
    public String getCiudad() { return ciudad; }
    public String getPais() { return pais; }
    public String getEstado() { return estado; }
}
