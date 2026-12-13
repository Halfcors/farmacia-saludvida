package com.uisrael.demo.domain.repository;

import com.uisrael.demo.domain.model.Ruta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RutaRepository extends JpaRepository<Ruta, Long> {

    Optional<Ruta> findByPedidoIdPedido(Long idPedido);

    List<Ruta> findByVehiculoIdVehiculoAndEstado(Long idVehiculo, Ruta.EstadoRuta estado);

    List<Ruta> findByConductorIdUsuario(Long idUsuario);
}
