package com.almacen.service.impl;

import com.almacen.dto.ClienteDireccionRequest;
import com.almacen.dto.ClienteDireccionResponse;
import com.almacen.entity.Cliente;
import com.almacen.entity.ClienteDireccion;
import com.almacen.entity.Direccion;
import com.almacen.repository.ClienteDireccionRepository;
import com.almacen.repository.ClienteRepository;
import com.almacen.repository.DireccionRepository;
import com.almacen.service.ClienteDireccionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@Transactional
public class ClienteDireccionServiceImpl implements ClienteDireccionService {

    private final ClienteDireccionRepository repository;
    private final ClienteRepository clienteRepository;
    private final DireccionRepository direccionRepository;

    public ClienteDireccionServiceImpl(ClienteDireccionRepository repository,
                                       ClienteRepository clienteRepository,
                                       DireccionRepository direccionRepository) {
        this.repository = repository;
        this.clienteRepository = clienteRepository;
        this.direccionRepository = direccionRepository;
    }

    @Override
    public ClienteDireccionResponse crear(ClienteDireccionRequest request) {
        Cliente cliente = buscarCliente(request.getClienteId());
        Direccion direccion = buscarDireccion(request.getDireccionId());
        validarPropietario(cliente, direccion);
        validarSinDuplicado(cliente.getId(), direccion.getId(), null);
        return mapear(repository.save(new ClienteDireccion(cliente, direccion)));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ClienteDireccionResponse> buscarPorId(Long id) {
        return repository.findByIdWithReferences(id).map(this::mapear);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClienteDireccionResponse> listarTodos() {
        return repository.findAllWithReferences().stream().map(this::mapear).toList();
    }

    @Override
    public ClienteDireccionResponse actualizar(Long id, ClienteDireccionRequest request) {
        ClienteDireccion relacion = repository.findByIdWithReferences(id)
                .orElseThrow(() -> new NoSuchElementException("Relación no encontrada: " + id));
        Cliente cliente = buscarCliente(request.getClienteId());
        Direccion direccion = buscarDireccion(request.getDireccionId());
        validarPropietario(cliente, direccion);
        validarSinDuplicado(cliente.getId(), direccion.getId(), id);
        relacion.setCliente(cliente);
        relacion.setDireccion(direccion);
        return mapear(repository.save(relacion));
    }

    @Override
    public void eliminar(Long id) {
        ClienteDireccion relacion = repository.findByIdWithReferences(id)
                .orElseThrow(() -> new NoSuchElementException("Relación no encontrada: " + id));
        Long direccionId = relacion.getDireccion().getId();
        repository.delete(relacion);
        if (!repository.existsByDireccion_Id(direccionId)) {
            direccionRepository.deleteById(direccionId);
        }
    }

    private Cliente buscarCliente(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Cliente no encontrado: " + id));
    }

    private Direccion buscarDireccion(Long id) {
        return direccionRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Dirección no encontrada: " + id));
    }

    private void validarPropietario(Cliente cliente, Direccion direccion) {
        if (direccion.getCliente() == null
                || !cliente.getId().equals(direccion.getCliente().getId())) {
            throw new IllegalStateException("La dirección no pertenece al cliente indicado.");
        }
    }

    private void validarSinDuplicado(Long clienteId, Long direccionId, Long relacionActualId) {
        boolean existe = relacionActualId == null
                ? repository.existsByCliente_IdAndDireccion_Id(clienteId, direccionId)
                : repository.existsByCliente_IdAndDireccion_IdAndIdNot(
                        clienteId, direccionId, relacionActualId);
        if (existe) {
            throw new IllegalStateException("El cliente ya tiene asociada esa dirección.");
        }
    }

    private ClienteDireccionResponse mapear(ClienteDireccion relacion) {
        Direccion direccion = relacion.getDireccion();
        String descripcion = String.join(", ",
                direccion.getCalle() + " " + direccion.getNumero(),
                direccion.getColonia(),
                direccion.getCiudad(),
                direccion.getEstado(),
                direccion.getPais());
        return new ClienteDireccionResponse(
                relacion.getId(),
                relacion.getCliente().getId(),
                relacion.getCliente().getNombre(),
                direccion.getId(),
                descripcion,
                direccion.getPrincipal());
    }
}
