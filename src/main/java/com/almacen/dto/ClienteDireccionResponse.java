package com.almacen.dto;

public class ClienteDireccionResponse {

    private final Long id;
    private final Long clienteId;
    private final String clienteNombre;
    private final Long direccionId;
    private final String direccionDescripcion;

    public ClienteDireccionResponse(Long id, Long clienteId, String clienteNombre,
                                    Long direccionId, String direccionDescripcion) {
        this.id = id;
        this.clienteId = clienteId;
        this.clienteNombre = clienteNombre;
        this.direccionId = direccionId;
        this.direccionDescripcion = direccionDescripcion;
    }

    public Long getId() { return id; }
    public Long getClienteId() { return clienteId; }
    public String getClienteNombre() { return clienteNombre; }
    public Long getDireccionId() { return direccionId; }
    public String getDireccionDescripcion() { return direccionDescripcion; }
}
