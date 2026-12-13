package com.uisrael.demo.repository;

import com.uisrael.demo.entity.Laboratorio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface LaboratorioRepository extends JpaRepository<Laboratorio, Long> {
    Optional<Laboratorio> findByRuc(String ruc);
    boolean existsByRuc(String ruc);
}
