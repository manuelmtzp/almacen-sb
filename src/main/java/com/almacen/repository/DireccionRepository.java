package com.almacen.repository;

import com.almacen.entity.Direccion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DireccionRepository extends JpaRepository<Direccion, Long> {
    List<Direccion> findAllByCliente_Id(Long clienteId);
    boolean existsByCliente_IdAndPrincipal(Long clienteId, String principal);
    boolean existsByCliente_IdAndPrincipalAndIdNot(Long clienteId, String principal, Long id);
}
