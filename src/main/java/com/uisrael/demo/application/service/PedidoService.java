package com.uisrael.demo.application.service;

import com.uisrael.demo.domain.model.Pedido;
import com.uisrael.demo.domain.model.Pedido.EstadoPedido;

import java.util.List;
import java.util.Optional;

/**
 * HU-008: Crear pedido de venta
 * HU-009: Gestionar estados de pedido
 */
public interface PedidoService {

    Pedido crear(Pedido pedido);

    Optional<Pedido> buscarPorId(Long id);

    Optional<Pedido> buscarPorNumero(String numeroPedido);

    List<Pedido> listarTodos();

    List<Pedido> listarPorCliente(Long idCliente);

    List<Pedido> listarPorEstado(EstadoPedido estado);

    Pedido avanzarEstado(Long id);

    Pedido cancelar(Long id);

    void eliminar(Long id);
}
