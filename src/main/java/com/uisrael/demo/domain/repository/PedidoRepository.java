package com.uisrael.demo.domain.repository;

import com.uisrael.demo.domain.model.Pedido;
import com.uisrael.demo.domain.model.Pedido.EstadoPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    Optional<Pedido> findByNumeroPedido(String numeroPedido);

    List<Pedido> findByClienteIdCliente(Long idCliente);

    List<Pedido> findByEstado(EstadoPedido estado);

    List<Pedido> findByFarmaciaIdFarmacia(Long idFarmacia);

    boolean existsByNumeroPedido(String numeroPedido);
}
