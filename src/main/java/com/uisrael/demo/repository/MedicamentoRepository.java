package com.uisrael.demo.repository;

import com.uisrael.demo.entity.Medicamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface MedicamentoRepository extends JpaRepository<Medicamento, Long> {
    Optional<Medicamento> findByCodigo(String codigo);
    List<Medicamento> findByActivoTrue();
    List<Medicamento> findByCategoriaIdCategoria(Long idCategoria);
    List<Medicamento> findByNombreContainingIgnoreCase(String nombre);

    @Query("SELECT m FROM Medicamento m WHERE m.fechaVencimiento <= :fecha AND m.activo = true")
    List<Medicamento> findMedicamentosPorVencer(LocalDate fecha);
}
