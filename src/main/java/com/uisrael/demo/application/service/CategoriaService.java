package com.uisrael.demo.application.service;

import com.uisrael.demo.domain.model.Categoria;

import java.util.List;
import java.util.Optional;

public interface CategoriaService {

    Categoria registrar(Categoria categoria);

    Categoria actualizar(Long id, Categoria categoria);

    Optional<Categoria> buscarPorId(Long id);

    List<Categoria> listarTodas();

    void eliminar(Long id);
}
