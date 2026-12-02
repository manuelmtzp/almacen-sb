package com.almacen.service;

import com.almacen.dto.ClienteDireccionRequest;
import com.almacen.dto.ClienteDireccionResponse;

import java.util.List;
import java.util.Optional;

public interface ClienteDireccionService {
    ClienteDireccionResponse crear(ClienteDireccionRequest request);
    Optional<ClienteDireccionResponse> buscarPorId(Long id);
    List<ClienteDireccionResponse> listarTodos();
    ClienteDireccionResponse actualizar(Long id, ClienteDireccionRequest request);
    void eliminar(Long id);
}
