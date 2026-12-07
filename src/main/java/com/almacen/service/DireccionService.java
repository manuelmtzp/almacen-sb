package com.almacen.service;

import com.almacen.dto.DireccionRequest;
import com.almacen.dto.DireccionResponse;

import java.util.List;
import java.util.Optional;

public interface DireccionService {
    DireccionResponse crear(DireccionRequest request);
    Optional<DireccionResponse> buscarPorId(Long id);
    List<DireccionResponse> listarTodos();
    List<DireccionResponse> listarPorCliente(Long clienteId);
    DireccionResponse actualizar(Long id, DireccionRequest request);
    void eliminar(Long id);
}
