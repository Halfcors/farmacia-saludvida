package com.uisrael.demo.service.impl;

import com.uisrael.demo.entity.Medicamento;
import com.uisrael.demo.repository.MedicamentoRepository;
import com.uisrael.demo.service.MedicamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MedicamentoServiceImpl implements MedicamentoService {

    private final MedicamentoRepository medicamentoRepository;

    @Override
    public List<Medicamento> listarTodos() {
        return medicamentoRepository.findAll();
    }

    @Override
    public List<Medicamento> listarActivos() {
        return medicamentoRepository.findByActivoTrue();
    }

    @Override
    public Optional<Medicamento> buscarPorId(Long id) {
        return medicamentoRepository.findById(id);
    }

    @Override
    public Optional<Medicamento> buscarPorCodigo(String codigo) {
        return medicamentoRepository.findByCodigo(codigo);
    }

    @Override
    public List<Medicamento> buscarPorNombre(String nombre) {
        return medicamentoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    @Override
    public List<Medicamento> listarPorCategoria(Long idCategoria) {
        return medicamentoRepository.findByCategoriaIdCategoria(idCategoria);
    }

    @Override
    public List<Medicamento> listarPorVencer() {
        LocalDate en30Dias = LocalDate.now().plusDays(30);
        return medicamentoRepository.findMedicamentosPorVencer(en30Dias);
    }

    @Override
    public Medicamento guardar(Medicamento medicamento) {
        return medicamentoRepository.save(medicamento);
    }

    @Override
    public void eliminar(Long id) {
        medicamentoRepository.deleteById(id);
    }
}
