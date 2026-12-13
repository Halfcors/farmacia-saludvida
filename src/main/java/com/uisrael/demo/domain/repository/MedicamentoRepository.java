package com.uisrael.demo.domain.repository;

import com.uisrael.demo.domain.model.Medicamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MedicamentoRepository extends JpaRepository<Medicamento, Long> {

    List<Medicamento> findByActivoTrue();

    List<Medicamento> findByNombreContainingIgnoreCaseAndActivoTrue(String nombre);

    List<Medicamento> findByCategoriaIdCategoriaAndActivoTrue(Long idCategoria);

    boolean existsByCodigo(String codigo);

    @Query("SELECT m FROM Medicamento m WHERE m.activo = true AND m.fechaVencimiento <= :fechaLimite")
    List<Medicamento> findMedicamentosPorVencer(LocalDate fechaLimite);
}
