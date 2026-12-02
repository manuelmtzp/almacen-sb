package com.almacen.controller;

import com.almacen.dto.ClienteDireccionRequest;
import com.almacen.dto.ClienteDireccionResponse;
import com.almacen.service.ClienteDireccionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes-direcciones")
public class ClienteDireccionController {

    private final ClienteDireccionService servicio;

    public ClienteDireccionController(ClienteDireccionService servicio) {
        this.servicio = servicio;
    }

    @PostMapping
    public ResponseEntity<ClienteDireccionResponse> crear(
            @Valid @RequestBody ClienteDireccionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.crear(request));
    }

    @GetMapping
    public ResponseEntity<List<ClienteDireccionResponse>> listar() {
        return ResponseEntity.ok(servicio.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteDireccionResponse> buscarPorId(@PathVariable Long id) {
        return servicio.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteDireccionResponse> actualizar(
            @PathVariable Long id, @Valid @RequestBody ClienteDireccionRequest request) {
        return ResponseEntity.ok(servicio.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
