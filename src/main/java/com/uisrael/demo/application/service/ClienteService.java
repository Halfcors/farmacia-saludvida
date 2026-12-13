package com.uisrael.demo.application.service;

import com.uisrael.demo.domain.model.Cliente;
import com.uisrael.demo.domain.model.Cliente.TipoCliente;

import java.util.List;
import java.util.Optional;

/**
 * HU-006: Registrar cliente
 * HU-007: Segmentar clientes automáticamente
 */
public interface ClienteService {

    Cliente registrar(Cliente cliente);

    Cliente actualizar(Long id, Cliente cliente);

    Optional<Cliente> buscarPorId(Long id);

    Optional<Cliente> buscarPorCedulaRuc(String cedulaRuc);

    List<Cliente> listarActivos();

    List<Cliente> buscarPorNombre(String nombre);

    List<Cliente> listarPorTipo(TipoCliente tipo);

    Cliente actualizarTipo(Long id, TipoCliente nuevoTipo);

    void eliminar(Long id);
}
