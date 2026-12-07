package com.almacen.service.impl;

import com.almacen.dto.ClienteRequest;
import com.almacen.dto.ClienteResponse;
import com.almacen.dto.DireccionRequest;
import com.almacen.entity.Cliente;
import com.almacen.entity.ClienteDireccion;
import com.almacen.entity.Direccion;
import com.almacen.repository.ClienteDireccionRepository;
import com.almacen.repository.ClienteRepository;
import com.almacen.repository.DireccionRepository;
import com.almacen.service.ClienteService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.HashSet;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;

/**
 * [S] Single Responsibility: una sola razón para cambiar → CRUD de clientes.
 * [D] Dependency Inversion: recibe ClienteRepository (abstracción JPA), no una implementación concreta.
 * [O] Open/Closed: se puede extender (añadir métodos) sin modificar esta clase.
 */
@Service
@Transactional
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository repository;
    private final ClienteDireccionRepository clienteDireccionRepository;
    private final DireccionRepository direccionRepository;

    public ClienteServiceImpl(ClienteRepository repository,
                              ClienteDireccionRepository clienteDireccionRepository,
                              DireccionRepository direccionRepository) {
        this.repository = repository;
        this.clienteDireccionRepository = clienteDireccionRepository;
        this.direccionRepository = direccionRepository;
    }

    @Override
    public ClienteResponse crear(ClienteRequest request) {
        if (repository.existsByAliasName(request.getAliasName())) {
            throw new IllegalStateException("Ya existe un cliente con el alias: " + request.getAliasName());
        }
        Cliente cliente = new Cliente(request.getNombre(), request.getAliasName(), request.getRfc());
        Cliente guardado = repository.save(cliente);
        sincronizarDirecciones(guardado, request.getDirecciones());
        return mapear(guardado);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ClienteResponse> buscarPorId(Long id) {
        return repository.findById(id).map(this::mapear);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ClienteResponse> buscarPorAliasName(String aliasName) {
        return repository.findByAliasName(aliasName).map(this::mapear);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClienteResponse> listarTodos() {
        return repository.findAll().stream().map(this::mapear).toList();
    }

    @Override
    public ClienteResponse actualizar(Long id, ClienteRequest request) {
        if (id == null) {
            throw new IllegalArgumentException("El ID del cliente no puede ser nulo");
        }
        if (request == null) {
            throw new IllegalArgumentException("La solicitud del cliente no puede ser nula");
        }
        Cliente cliente = repository.findByIdForUpdate(id)
            .orElseThrow(() -> new java.util.NoSuchElementException("Cliente no encontrado: " + id));
        if (!cliente.getAliasName().equals(request.getAliasName())
                && repository.existsByAliasName(request.getAliasName())) {
            throw new IllegalStateException("Ya existe un cliente con el alias: " + request.getAliasName());
        }
        cliente.setNombre(request.getNombre());
        cliente.setAliasName(request.getAliasName());
        cliente.setRfc(request.getRfc());
        sincronizarDirecciones(cliente, request.getDirecciones());
        return mapear(repository.save(cliente));
    }

    @Override
    public void eliminar(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El ID del cliente no puede ser nulo");
        }
        if (!repository.existsById(id)) {
            throw new java.util.NoSuchElementException("Cliente no encontrado: " + id);
        }
        if (clienteDireccionRepository.existsByCliente_Id(id)
                || !direccionRepository.findAllByCliente_Id(id).isEmpty()) {
            throw new IllegalStateException("Desvincula las direcciones del cliente antes de eliminarlo.");
        }
        repository.deleteById(id);
    }

    private ClienteResponse mapear(Cliente p) {
        return new ClienteResponse(
                p.getId(), p.getNombre(), p.getAliasName(), p.getRfc(),
                p.getFAlta(), p.getFBaja(),
                p.isActivo(), p.getFechaActualizacion());
    }

    private void sincronizarDirecciones(Cliente cliente, List<DireccionRequest> solicitudes) {
        if (solicitudes == null) {
            return;
        }

        List<ClienteDireccion> relacionesActuales =
                clienteDireccionRepository.findAllByCliente_Id(cliente.getId());
        Set<Long> direccionesSolicitadas = new HashSet<>();

        for (DireccionRequest solicitud : solicitudes) {
            if (solicitud.getPrincipal() == null || solicitud.getPrincipal().isBlank()) {
                throw new IllegalArgumentException("Se requiere un código principal para la dirección.");
            }
            String principal = solicitud.getPrincipal().trim().toUpperCase(Locale.ROOT);
            if (principal.length() != 1) {
                throw new IllegalArgumentException("El código principal debe ser un solo carácter.");
            }
            Direccion direccion = solicitud.getId() == null
                    ? new Direccion(
                            solicitud.getCalle(), solicitud.getNumero(), solicitud.getColonia(),
                            solicitud.getCiudad(), solicitud.getPais(), solicitud.getEstado())
                    : direccionRepository.findById(solicitud.getId())
                            .orElseThrow(() -> new java.util.NoSuchElementException(
                                    "Dirección no encontrada: " + solicitud.getId()));

            if (solicitud.getId() != null) {
                if (!cliente.getId().equals(direccion.getCliente().getId())) {
                    throw new IllegalStateException(
                            "La dirección no pertenece al cliente indicado.");
                }
                direccion.setCalle(solicitud.getCalle());
                direccion.setNumero(solicitud.getNumero());
                direccion.setColonia(solicitud.getColonia());
                direccion.setCiudad(solicitud.getCiudad());
                direccion.setPais(solicitud.getPais());
                direccion.setEstado(solicitud.getEstado());
            }

            boolean principalDuplicado = solicitud.getId() == null
                    ? direccionRepository.existsByCliente_IdAndPrincipal(cliente.getId(), principal)
                    : direccionRepository.existsByCliente_IdAndPrincipalAndIdNot(
                            cliente.getId(), principal, solicitud.getId());
            if (principalDuplicado) {
                throw new IllegalStateException(
                        "Ese código de dirección ya está asignado al cliente.");
            }
            direccion.setCliente(cliente);
            direccion.setPrincipal(principal);
            direccion = direccionRepository.save(direccion);
            if (!direccionesSolicitadas.add(direccion.getId())) {
                continue;
            }
            if (!clienteDireccionRepository.existsByCliente_IdAndDireccion_Id(
                    cliente.getId(), direccion.getId())) {
                clienteDireccionRepository.save(new ClienteDireccion(cliente, direccion));
            }
        }

        for (ClienteDireccion relacion : relacionesActuales) {
            Long direccionId = relacion.getDireccion().getId();
            if (!direccionesSolicitadas.contains(direccionId)) {
                clienteDireccionRepository.delete(relacion);
                if (!clienteDireccionRepository.existsByDireccion_Id(direccionId)) {
                    direccionRepository.deleteById(direccionId);
                }
            }
        }
    }
}   