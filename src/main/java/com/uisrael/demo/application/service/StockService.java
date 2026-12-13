package com.uisrael.demo.application.service;

import com.uisrael.demo.domain.model.Stock;

import java.util.List;
import java.util.Optional;

/**
 * HU-004: Registrar stock por farmacia
 * HU-005: Consultar disponibilidad entre farmacias
 */
public interface StockService {

    Stock registrar(Stock stock);

    Stock actualizar(Long id, Stock stock);

    Optional<Stock> buscarPorId(Long id);

    Optional<Stock> buscarPorMedicamentoYFarmacia(Long idMedicamento, Long idFarmacia);

    List<Stock> listarPorFarmacia(Long idFarmacia);

    List<Stock> consultarDisponibilidadEnRed(Long idMedicamento);

    void actualizarCantidad(Long idMedicamento, Long idFarmacia, int cantidad);
}
