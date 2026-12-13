package com.uisrael.demo.service;

import com.uisrael.demo.entity.Medicamento;
import java.util.List;
import java.util.Optional;

public interface MedicamentoService {
    List<Medicamento> listarTodos();
    List<Medicamento> listarActivos();
    Optional<Medicamento> buscarPorId(Long id);
    Optional<Medicamento> buscarPorCodigo(String codigo);
    List<Medicamento> buscarPorNombre(String nombre);
    List<Medicamento> listarPorCategoria(Long idCategoria);
    List<Medicamento> listarPorVencer();
    Medicamento guardar(Medicamento medicamento);
    void eliminar(Long id);
}
