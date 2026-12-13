package com.uisrael.demo.domain.repository;

import com.uisrael.demo.domain.model.Stock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StockRepository extends JpaRepository<Stock, Long> {

    Optional<Stock> findByMedicamentoIdMedicamentoAndFarmaciaIdFarmacia(Long idMedicamento, Long idFarmacia);

    List<Stock> findByFarmaciaIdFarmacia(Long idFarmacia);

    List<Stock> findByMedicamentoIdMedicamento(Long idMedicamento);

    @Query("SELECT s FROM Stock s WHERE s.medicamento.idMedicamento = :idMedicamento AND s.cantidadDisponible > 0")
    List<Stock> findDisponibilidadPorMedicamento(Long idMedicamento);
}
