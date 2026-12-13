package com.uisrael.demo.domain.repository;

import com.uisrael.demo.domain.model.Cliente;
import com.uisrael.demo.domain.model.Cliente.TipoCliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByCedulaRuc(String cedulaRuc);

    boolean existsByCedulaRuc(String cedulaRuc);

    List<Cliente> findByActivoTrue();

    List<Cliente> findByTipoClienteAndActivoTrue(TipoCliente tipoCliente);

    List<Cliente> findByNombreContainingIgnoreCaseAndActivoTrue(String nombre);
}
