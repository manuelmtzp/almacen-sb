package com.almacen.repository;

import com.almacen.entity.Cliente;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Optional<Cliente> findByAliasName(String aliasName);
    boolean existsByAliasName(String aliasName);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select p from Cliente p where p.id = :id")
    Optional<Cliente> findByIdForUpdate(@Param("id") Long id);
}