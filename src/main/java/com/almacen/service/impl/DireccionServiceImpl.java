package com.almacen.service.impl;

import com.almacen.dto.DireccionRequest;
import com.almacen.dto.DireccionResponse;
import com.almacen.entity.Cliente;
import com.almacen.entity.ClienteDireccion;
import com.almacen.entity.Direccion;
import com.almacen.repository.ClienteDireccionRepository;
import com.almacen.repository.ClienteRepository;
import com.almacen.repository.DireccionRepository;
import com.almacen.service.DireccionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@Transactional
public class DireccionServiceImpl implements DireccionService {

    private final DireccionRepository repository;
    private final ClienteDireccionRepository clienteDireccionRepository;
    private final ClienteRepository clienteRepository;

    public DireccionServiceImpl(DireccionRepository repository,
                                ClienteDireccionRepository clienteDireccionRepository,
                                ClienteRepository clienteRepository) {
        this.repository = repository;
        this.clienteDireccionRepository = clienteDireccionRepository;
        this.clienteRepository = clienteRepository;
    }

    @Override
    public DireccionResponse crear(DireccionRequest request) {
        Cliente cliente = buscarCliente(request.getClienteId());
        String principal = normalizarPrincipal(request.getPrincipal());
        validarPrincipalDisponible(cliente.getId(), principal, null);

        Direccion direccion = crearEntidad(request, cliente, principal);
        Direccion guardada = repository.save(direccion);
        clienteDireccionRepository.save(new ClienteDireccion(cliente, guardada));
        return mapear(guardada);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DireccionResponse> buscarPorId(Long id) {
        return repository.findById(id).map(this::mapear);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DireccionResponse> listarTodos() {
        return repository.findAll().stream().map(this::mapear).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<DireccionResponse> listarPorCliente(Long clienteId) {
        if (!clienteRepository.existsById(clienteId)) {
            throw new NoSuchElementException("Cliente no encontrado: " + clienteId);
        }
        return repository.findAllByCliente_Id(clienteId).stream().map(this::mapear).toList();
    }

    @Override
    public DireccionResponse actualizar(Long id, DireccionRequest request) {
        Direccion direccion = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Dirección no encontrada: " + id));
        Cliente cliente = buscarCliente(request.getClienteId());
        String principal = normalizarPrincipal(request.getPrincipal());
        if (!direccion.getCliente().getId().equals(cliente.getId())) {
            throw new IllegalStateException(
                    "No se puede reasignar una dirección a otro cliente desde esta operación.");
        }
        validarPrincipalDisponible(cliente.getId(), principal, id);

        direccion.setCalle(request.getCalle());
        direccion.setNumero(request.getNumero());
        direccion.setColonia(request.getColonia());
        direccion.setCiudad(request.getCiudad());
        direccion.setPais(request.getPais());
        direccion.setEstado(request.getEstado());
        direccion.setPrincipal(principal);
        direccion.setCliente(cliente);
        Direccion guardada = repository.save(direccion);
        sincronizarRelacion(cliente, guardada);
        return mapear(guardada);
    }

    @Override
    public void eliminar(Long id) {
        Direccion direccion = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Dirección no encontrada: " + id));
        clienteDireccionRepository.deleteAll(
                clienteDireccionRepository.findAllByDireccion_Id(id));
        repository.delete(direccion);
    }

    private Direccion crearEntidad(DireccionRequest request, Cliente cliente, String principal) {
        Direccion direccion = new Direccion(
                request.getCalle(), request.getNumero(), request.getColonia(),
                request.getCiudad(), request.getPais(), request.getEstado());
        direccion.setCliente(cliente);
        direccion.setPrincipal(principal);
        return direccion;
    }

    private Cliente buscarCliente(Long clienteId) {
        if (clienteId == null || clienteId <= 0) {
            throw new IllegalArgumentException("Se requiere un cliente válido para la dirección.");
        }
        return clienteRepository.findById(clienteId)
                .orElseThrow(() -> new NoSuchElementException("Cliente no encontrado: " + clienteId));
    }

    private String normalizarPrincipal(String principal) {
        if (principal == null || principal.isBlank()) {
            throw new IllegalArgumentException("Se requiere un código principal para la dirección.");
        }
        String normalized = principal.trim().toUpperCase(Locale.ROOT);
        if (normalized.length() != 1) {
            throw new IllegalArgumentException("El código principal debe ser un solo carácter.");
        }
        return normalized;
    }

    private void validarPrincipalDisponible(Long clienteId, String principal, Long direccionId) {
        boolean exists = direccionId == null
                ? repository.existsByCliente_IdAndPrincipal(clienteId, principal)
                : repository.existsByCliente_IdAndPrincipalAndIdNot(clienteId, principal, direccionId);
        if (exists) {
            throw new IllegalStateException(
                    "Ese código de dirección ya está asignado al cliente.");
        }
    }

    private void sincronizarRelacion(Cliente cliente, Direccion direccion) {
        List<ClienteDireccion> relaciones =
                clienteDireccionRepository.findAllByDireccion_Id(direccion.getId());
        if (relaciones.isEmpty()) {
            clienteDireccionRepository.save(new ClienteDireccion(cliente, direccion));
            return;
        }
        for (ClienteDireccion relacion : relaciones) {
            if (!relacion.getCliente().getId().equals(cliente.getId())) {
                throw new IllegalStateException(
                        "La relación de cliente de esta dirección no coincide con su propietario.");
            }
        }
    }

    private DireccionResponse mapear(Direccion direccion) {
        return new DireccionResponse(
                direccion.getId(), direccion.getCalle(), direccion.getNumero(),
                direccion.getColonia(), direccion.getCiudad(), direccion.getPais(),
                direccion.getEstado(), direccion.getPrincipal(), direccion.getCliente().getId());
    }
}
