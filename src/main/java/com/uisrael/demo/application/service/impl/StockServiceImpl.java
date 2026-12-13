package com.uisrael.demo.application.service.impl;

import com.uisrael.demo.application.service.StockService;
import com.uisrael.demo.domain.model.Stock;
import com.uisrael.demo.domain.repository.StockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * HU-004: Registrar stock por farmacia
 * HU-005: Consultar disponibilidad entre farmacias
 */
@Service
@RequiredArgsConstructor
@Transactional
public class StockServiceImpl implements StockService {

    private final StockRepository stockRepository;

    @Override
    public Stock registrar(Stock stock) {
        return stockRepository.save(stock);
    }

    @Override
    public Stock actualizar(Long id, Stock stock) {
        stockRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stock no encontrado con id: " + id));
        stock.setIdStock(id);
        return stockRepository.save(stock);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Stock> buscarPorId(Long id) {
        return stockRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Stock> buscarPorMedicamentoYFarmacia(Long idMedicamento, Long idFarmacia) {
        return stockRepository.findByMedicamentoIdMedicamentoAndFarmaciaIdFarmacia(idMedicamento, idFarmacia);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Stock> listarPorFarmacia(Long idFarmacia) {
        return stockRepository.findByFarmaciaIdFarmacia(idFarmacia);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Stock> consultarDisponibilidadEnRed(Long idMedicamento) {
        return stockRepository.findDisponibilidadPorMedicamento(idMedicamento);
    }

    @Override
    public void actualizarCantidad(Long idMedicamento, Long idFarmacia, int cantidad) {
        Stock stock = stockRepository
                .findByMedicamentoIdMedicamentoAndFarmaciaIdFarmacia(idMedicamento, idFarmacia)
                .orElseThrow(() -> new RuntimeException("Stock no encontrado para el medicamento y farmacia indicados"));
        stock.setCantidadDisponible(stock.getCantidadDisponible() + cantidad);
        stockRepository.save(stock);
    }
}
