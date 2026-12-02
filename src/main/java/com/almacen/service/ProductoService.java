package com.almacen.service;

import com.almacen.dto.ProductoRequest;
import com.almacen.dto.ProductoResponse;
import java.util.List;
import java.util.Optional;

/**
 * [D] Dependency Inversion: dependemos de esta abstracción, no de la implementación.
 * [I] Interface Segregation: interfaz pequeña y enfocada solo en productos.
 */
public interface ProductoService {
    ProductoResponse crear(ProductoRequest request);
    Optional<ProductoResponse> buscarPorId(Long id);
    Optional<ProductoResponse> buscarPorSku(String sku);
    List<ProductoResponse> listarTodos();
    ProductoResponse actualizar(Long id, ProductoRequest request);
    void eliminar(Long id);
}   