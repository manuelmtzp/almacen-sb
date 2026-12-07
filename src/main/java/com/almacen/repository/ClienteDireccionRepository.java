package com.almacen.repository;

import com.almacen.entity.ClienteDireccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ClienteDireccionRepository extends JpaRepository<ClienteDireccion, Long> {

    List<ClienteDireccion> findAllByCliente_Id(Long clienteId);
    List<ClienteDireccion> findAllByDireccion_Id(Long direccionId);

    boolean existsByCliente_IdAndDireccion_Id(Long clienteId, Long direccionId);

    boolean existsByCliente_IdAndDireccion_IdAndIdNot(Long clienteId, Long direccionId, Long id);

    boolean existsByCliente_Id(Long clienteId);

    boolean existsByDireccion_Id(Long direccionId);

    @Query("select cd from ClienteDireccion cd join fetch cd.cliente join fetch cd.direccion")
    List<ClienteDireccion> findAllWithReferences();

    @Query("select cd from ClienteDireccion cd join fetch cd.cliente join fetch cd.direccion where cd.id = :id")
    Optional<ClienteDireccion> findByIdWithReferences(@Param("id") Long id);
}
