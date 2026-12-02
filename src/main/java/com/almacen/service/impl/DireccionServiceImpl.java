package com.almacen.service.impl;

import com.almacen.dto.DireccionRequest;
import com.almacen.dto.DireccionResponse;
import com.almacen.entity.Direccion;
import com.almacen.repository.ClienteDireccionRepository;
import com.almacen.repository.DireccionRepository;
import com.almacen.service.DireccionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@Transactional
public class DireccionServiceImpl implements DireccionService {

    private final DireccionRepository repository;
    private final ClienteDireccionRepository clienteDireccionRepository;

    public DireccionServiceImpl(DireccionRepository repository,
                                ClienteDireccionRepository clienteDireccionRepository) {
        this.repository = repository;
        this.clienteDireccionRepository = clienteDireccionRepository;
    }

    @Override
    public DireccionResponse crear(DireccionRequest request) {
        Direccion direccion = new Direccion(
                request.getCalle(), request.getNumero(), request.getColonia(),
                request.getCiudad(), request.getPais(), request.getEstado());
        return mapear(repository.save(direccion));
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
    public DireccionResponse actualizar(Long id, DireccionRequest request) {
        Direccion direccion = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Dirección no encontrada: " + id));
        direccion.setCalle(request.getCalle());
        direccion.setNumero(request.getNumero());
        direccion.setColonia(request.getColonia());
        direccion.setCiudad(request.getCiudad());
        direccion.setPais(request.getPais());
        direccion.setEstado(request.getEstado());
        return mapear(repository.save(direccion));
    }

    @Override
    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Dirección no encontrada: " + id);
        }
        if (clienteDireccionRepository.existsByDireccion_Id(id)) {
            throw new IllegalStateException("Desvincula la dirección de sus clientes antes de eliminarla.");
        }
        repository.deleteById(id);
    }

    private DireccionResponse mapear(Direccion direccion) {
        return new DireccionResponse(
                direccion.getId(), direccion.getCalle(), direccion.getNumero(),
                direccion.getColonia(), direccion.getCiudad(), direccion.getPais(),
                direccion.getEstado());
    }
}
