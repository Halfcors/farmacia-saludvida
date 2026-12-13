package com.uisrael.demo.domain.repository;

import com.uisrael.demo.domain.model.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {

    List<Vehiculo> findByDisponibleTrueAndActivoTrue();

    Optional<Vehiculo> findByPlaca(String placa);

    boolean existsByPlaca(String placa);
}
