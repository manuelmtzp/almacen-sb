package com.almacen.service;

import java.util.List;
import java.util.Optional;

import com.almacen.dto.ClienteRequest;
import com.almacen.dto.ClienteResponse;

/**
 * [D] Dependency Inversion: dependemos de esta abstracción, no de la implementación.
 * [I] Interface Segregation: interfaz pequeña y enfocada solo en clientes.
 */
public interface ClienteService {
    ClienteResponse crear(ClienteRequest request);
    Optional<ClienteResponse> buscarPorId(Long id);
    Optional<ClienteResponse> buscarPorAliasName(String aliasName);
    List<ClienteResponse> listarTodos();
    ClienteResponse actualizar(Long id, ClienteRequest request);
    void eliminar(Long id);
}   