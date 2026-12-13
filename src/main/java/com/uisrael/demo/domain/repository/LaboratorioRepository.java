package com.uisrael.demo.domain.repository;

import com.uisrael.demo.domain.model.Laboratorio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LaboratorioRepository extends JpaRepository<Laboratorio, Long> {

    List<Laboratorio> findByActivoTrue();

    Optional<Laboratorio> findByRuc(String ruc);

    boolean existsByRuc(String ruc);
}
