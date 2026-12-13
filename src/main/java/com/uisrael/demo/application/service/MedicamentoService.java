package com.uisrael.demo.application.service;

import com.uisrael.demo.domain.model.Medicamento;

import java.util.List;
import java.util.Optional;

/**
 * HU-001: Registrar medicamento
 * HU-002: Consultar medicamentos
 * HU-003: Alertar medicamentos por vencer
 */
public interface MedicamentoService {

    Medicamento registrar(Medicamento medicamento);

    Medicamento actualizar(Long id, Medicamento medicamento);

    Optional<Medicamento> buscarPorId(Long id);

    List<Medicamento> listarActivos();

    List<Medicamento> buscarPorNombre(String nombre);

    List<Medicamento> listarPorCategoria(Long idCategoria);

    List<Medicamento> listarPorVencer();

    void eliminar(Long id);
}
