package com.uisrael.demo.application.service;

import com.uisrael.demo.domain.model.Usuario;

import java.util.List;
import java.util.Optional;

/**
 * HU-012: Gestionar usuarios del sistema
 */
public interface UsuarioService {

    Usuario registrar(Usuario usuario);

    Usuario actualizar(Long id, Usuario usuario);

    Optional<Usuario> buscarPorId(Long id);

    Optional<Usuario> buscarPorUsername(String username);

    List<Usuario> listarActivos();

    List<Usuario> listarPorRol(Long idRol);

    Usuario desactivar(Long id);

    Usuario activar(Long id);
}
