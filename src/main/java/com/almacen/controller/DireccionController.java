package com.almacen.controller;

import com.almacen.dto.DireccionRequest;
import com.almacen.dto.DireccionResponse;
import com.almacen.service.DireccionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/direcciones")
public class DireccionController {

    private final DireccionService servicio;

    public DireccionController(DireccionService servicio) {
        this.servicio = servicio;
    }

    @PostMapping
    public ResponseEntity<DireccionResponse> crear(@Valid @RequestBody DireccionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.crear(request));
    }

    @GetMapping
    public ResponseEntity<List<DireccionResponse>> listar() {
        return ResponseEntity.ok(servicio.listarTodos());
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<DireccionResponse>> listarPorCliente(@PathVariable Long clienteId) {
        return ResponseEntity.ok(servicio.listarPorCliente(clienteId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DireccionResponse> buscarPorId(@PathVariable Long id) {
        return servicio.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<DireccionResponse> actualizar(@PathVariable Long id,
                                                         @Valid @RequestBody DireccionRequest request) {
        return ResponseEntity.ok(servicio.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
