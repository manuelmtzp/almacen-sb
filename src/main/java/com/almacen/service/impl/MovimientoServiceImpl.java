package com.almacen.service.impl;

import com.almacen.dto.MovimientoRequest;
import com.almacen.dto.MovimientoResponse;
import com.almacen.entity.Movimiento;
import com.almacen.entity.Producto;
import com.almacen.repository.MovimientoRepository;
import com.almacen.repository.ProductoRepository;
import com.almacen.service.MovimientoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/**
 * [S] Single Responsibility: solo gestiona movimientos de inventario.
 * [D] Dependency Inversion: depende de interfaces (repositories), no de implementaciones.
 */
@Service
@Transactional
public class MovimientoServiceImpl implements MovimientoService {

    private final MovimientoRepository movRepo;
    private final ProductoRepository prodRepo;

    public MovimientoServiceImpl(MovimientoRepository movRepo, ProductoRepository prodRepo) {
        this.movRepo = movRepo;
        this.prodRepo = prodRepo;
    }

    @Override
    public MovimientoResponse registrar(MovimientoRequest request) {
        Producto producto = bloquearProducto(request.getProductoId());
        aplicarMovimiento(producto, request.getTipo(), request.getCantidad());
        prodRepo.save(producto);

        Movimiento movimiento = new Movimiento(producto, request.getTipo(), request.getCantidad(), request.getMotivo());
        return mapear(movRepo.save(movimiento));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovimientoResponse> listarTodos() {
        return movRepo.findAll().stream().map(this::mapear).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public MovimientoResponse buscarPorId(Long id) {
        return movRepo.findById(id).map(this::mapear)
            .orElseThrow(() -> new NoSuchElementException("Movimiento no encontrado: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovimientoResponse> historialPorProducto(Long productoId) {
        return movRepo.findByProductoId(productoId).stream().map(this::mapear).toList();
    }

    @Override
    public MovimientoResponse actualizar(Long id, MovimientoRequest request) {
        Movimiento movimiento = movRepo.findByIdForUpdate(id)
            .orElseThrow(() -> new NoSuchElementException("Movimiento no encontrado: " + id));
        Long productoAnteriorId = movimiento.getProducto().getId();
        Map<Long, Producto> productos = bloquearProductos(productoAnteriorId, request.getProductoId());
        Producto productoAnterior = productos.get(productoAnteriorId);
        Producto productoNuevo = productos.get(request.getProductoId());

        revertirMovimiento(productoAnterior, movimiento.getTipo(), movimiento.getCantidad());
        aplicarMovimiento(productoNuevo, request.getTipo(), request.getCantidad());

        movimiento.setProducto(productoNuevo);
        movimiento.setTipo(request.getTipo());
        movimiento.setCantidad(request.getCantidad());
        movimiento.setMotivo(request.getMotivo());

        prodRepo.save(productoAnterior);
        if (!productoNuevo.getId().equals(productoAnteriorId)) {
            prodRepo.save(productoNuevo);
        }
        return mapear(movRepo.save(movimiento));
    }

    @Override
    public void eliminar(Long id) {
        Movimiento movimiento = movRepo.findByIdForUpdate(id)
            .orElseThrow(() -> new NoSuchElementException("Movimiento no encontrado: " + id));
        Producto producto = bloquearProducto(movimiento.getProducto().getId());
        revertirMovimiento(producto, movimiento.getTipo(), movimiento.getCantidad());
        prodRepo.save(producto);
        movRepo.delete(movimiento);
    }

    private Producto bloquearProducto(Long id) {
        return prodRepo.findByIdForUpdate(id)
            .orElseThrow(() -> new NoSuchElementException("Producto no encontrado: " + id));
    }

    private Map<Long, Producto> bloquearProductos(Long... ids) {
        List<Long> idsOrdenados = new ArrayList<>(List.of(ids));
        idsOrdenados.sort(Comparator.naturalOrder());
        Map<Long, Producto> productos = new HashMap<>();
        for (Long id : idsOrdenados) {
            productos.put(id, bloquearProducto(id));
        }
        return productos;
    }

    private void aplicarMovimiento(Producto producto, Movimiento.Tipo tipo, int cantidad) {
        int ajuste = tipo == Movimiento.Tipo.ENTRADA ? cantidad : -cantidad;
        ajustarStock(producto, ajuste);
    }

    private void revertirMovimiento(Producto producto, Movimiento.Tipo tipo, int cantidad) {
        int ajuste = tipo == Movimiento.Tipo.ENTRADA ? -cantidad : cantidad;
        ajustarStock(producto, ajuste);
    }

    private void ajustarStock(Producto producto, int ajuste) {
        long stockNuevo = (long) producto.getCantidad() + ajuste;
        if (stockNuevo < 0) {
            throw new IllegalStateException("Stock insuficiente para aplicar el movimiento. Disponible: "
                + producto.getCantidad());
        }
        if (stockNuevo > Integer.MAX_VALUE) {
            throw new IllegalStateException("La cantidad excede el máximo permitido.");
        }
        producto.setCantidad((int) stockNuevo);
    }

    private MovimientoResponse mapear(Movimiento movimiento) {
        Producto producto = movimiento.getProducto();
        return new MovimientoResponse(
            movimiento.getId(), producto.getId(), producto.getNombre(), producto.getSku(),
            movimiento.getTipo(), movimiento.getCantidad(), movimiento.getMotivo(), movimiento.getFecha()
        );
    }
}