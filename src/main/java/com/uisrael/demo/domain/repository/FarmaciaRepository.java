package com.uisrael.demo.domain.repository;

import com.uisrael.demo.domain.model.Farmacia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FarmaciaRepository extends JpaRepository<Farmacia, Long> {

    List<Farmacia> findByActivoTrue();
}
