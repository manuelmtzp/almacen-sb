package com.almacen.service.impl;

import com.almacen.dto.ProductoRequest;
import com.almacen.dto.ProductoResponse;
import com.almacen.entity.Producto;
import com.almacen.repository.ProductoRepository;
import com.almacen.service.ProductoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * [S] Single Responsibility: una sola razón para cambiar → CRUD de productos.
 * [D] Dependency Inversion: recibe ProductoRepository (abstracción JPA), no una implementación concreta.
 * [O] Open/Closed: se puede extender (añadir métodos) sin modificar esta clase.
 */
@Service
@Transactional
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository repository;

    // [D] Inyección por constructor (inmutable)
    public ProductoServiceImpl(ProductoRepository repository) {
        this.repository = repository;
    }

    @Override
    public ProductoResponse crear(ProductoRequest request) {
        if (repository.existsBySku(request.getSku())) {
            throw new IllegalStateException("Ya existe un producto con el SKU: " + request.getSku());
        }
        Producto p = new Producto(
            request.getNombre(), request.getSku(), request.getCategoria(),
            request.getCantidad(), request.getUbicacion()
        );
        Producto guardado = repository.save(p);
        return mapear(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductoResponse> buscarPorId(Long id) {
        return repository.findById(id).map(this::mapear);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductoResponse> buscarPorSku(String sku) {
        return repository.findBySku(sku).map(this::mapear);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponse> listarTodos() {
        return repository.findAll().stream().map(this::mapear).toList();
    }

    @Override
    public ProductoResponse actualizar(Long id, ProductoRequest request) {
        if (id == null) {
            throw new IllegalArgumentException("El ID del producto no puede ser nulo");
        }
        if (request == null) {
            throw new IllegalArgumentException("La solicitud de actualización no puede ser nula");
        }
        Producto p = repository.findByIdForUpdate(id)
            .orElseThrow(() -> new java.util.NoSuchElementException("Producto no encontrado: " + id));
        if (!p.getSku().equals(request.getSku()) && repository.existsBySku(request.getSku())) {
            throw new IllegalStateException("Ya existe un producto con el SKU: " + request.getSku());
        }
        p.setNombre(request.getNombre());
        p.setSku(request.getSku());
        p.setCategoria(request.getCategoria());
        p.setCantidad(request.getCantidad());
        p.setUbicacion(request.getUbicacion());
        return mapear(repository.save(p));
    }

    @Override
    public void eliminar(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El ID del producto no puede ser nulo");
        }
        if (!repository.existsById(id)) {
            throw new RuntimeException("Producto no encontrado: " + id);
        }
        repository.deleteById(id);
    }

    private ProductoResponse mapear(Producto p) {
        return new ProductoResponse(p.getId(), p.getNombre(), p.getSku(),
                p.getCategoria(), p.getCantidad(), p.getUbicacion());
    }
}   