package com.almacen.dto;

public class ClienteDireccionResponse {

    private final Long id;
    private final Long clienteId;
    private final String clienteNombre;
    private final Long direccionId;
    private final String direccionDescripcion;
    private final String principal;

    public ClienteDireccionResponse(Long id, Long clienteId, String clienteNombre,
                                    Long direccionId, String direccionDescripcion,
                                    String principal) {
        this.id = id;
        this.clienteId = clienteId;
        this.clienteNombre = clienteNombre;
        this.direccionId = direccionId;
        this.direccionDescripcion = direccionDescripcion;
        this.principal = principal;
    }

    public Long getId() { return id; }
    public Long getClienteId() { return clienteId; }
    public String getClienteNombre() { return clienteNombre; }
    public Long getDireccionId() { return direccionId; }
    public String getDireccionDescripcion() { return direccionDescripcion; }
    public String getPrincipal() { return principal; }
}
