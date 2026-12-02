package com.almacen.service;

import com.almacen.dto.MovimientoRequest;
import com.almacen.dto.MovimientoResponse;
import java.util.List;

/**
 * [S] Single Responsibility: solo gestiona movimientos de inventario.
 * [I] Interface Segregation: interfaz mínima y cohesiva.
 */
public interface MovimientoService {
    MovimientoResponse registrar(MovimientoRequest request);
    List<MovimientoResponse> listarTodos();
    MovimientoResponse buscarPorId(Long id);
    List<MovimientoResponse> historialPorProducto(Long productoId);
    MovimientoResponse actualizar(Long id, MovimientoRequest request);
    void eliminar(Long id);
}