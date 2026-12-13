package com.uisrael.demo.application.service.impl;

import com.uisrael.demo.application.service.MedicamentoService;
import com.uisrael.demo.domain.model.Medicamento;
import com.uisrael.demo.domain.repository.MedicamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * HU-001: Registrar medicamento
 * HU-002: Consultar medicamentos
 * HU-003: Alertar medicamentos por vencer (próximos 30 días)
 */
@Service
@RequiredArgsConstructor
@Transactional
public class MedicamentoServiceImpl implements MedicamentoService {

    private final MedicamentoRepository medicamentoRepository;

    @Override
    public Medicamento registrar(Medicamento medicamento) {
        if (medicamentoRepository.existsByCodigo(medicamento.getCodigo())) {
            throw new IllegalArgumentException("Ya existe un medicamento con el código: " + medicamento.getCodigo());
        }
        return medicamentoRepository.save(medicamento);
    }

    @Override
    public Medicamento actualizar(Long id, Medicamento medicamento) {
        medicamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medicamento no encontrado con id: " + id));
        medicamento.setIdMedicamento(id);
        return medicamentoRepository.save(medicamento);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Medicamento> buscarPorId(Long id) {
        return medicamentoRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Medicamento> listarActivos() {
        return medicamentoRepository.findByActivoTrue();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Medicamento> buscarPorNombre(String nombre) {
        return medicamentoRepository.findByNombreContainingIgnoreCaseAndActivoTrue(nombre);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Medicamento> listarPorCategoria(Long idCategoria) {
        return medicamentoRepository.findByCategoriaIdCategoriaAndActivoTrue(idCategoria);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Medicamento> listarPorVencer() {
        LocalDate fechaLimite = LocalDate.now().plusDays(30);
        return medicamentoRepository.findMedicamentosPorVencer(fechaLimite);
    }

    @Override
    public void eliminar(Long id) {
        Medicamento medicamento = medicamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medicamento no encontrado con id: " + id));
        medicamento.setActivo(false);
        medicamentoRepository.save(medicamento);
    }
}
