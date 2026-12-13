package com.uisrael.demo.application.service.impl;

import com.uisrael.demo.application.service.ClienteService;
import com.uisrael.demo.domain.model.Cliente;
import com.uisrael.demo.domain.model.Cliente.TipoCliente;
import com.uisrael.demo.domain.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * HU-006: Registrar cliente (valida cédula/RUC único, formato correo)
 * HU-007: Segmentar clientes automáticamente
 */
@Service
@RequiredArgsConstructor
@Transactional
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    @Override
    public Cliente registrar(Cliente cliente) {
        if (clienteRepository.existsByCedulaRuc(cliente.getCedulaRuc())) {
            throw new IllegalArgumentException("Ya existe un cliente con la cédula/RUC: " + cliente.getCedulaRuc());
        }
        return clienteRepository.save(cliente);
    }

    @Override
    public Cliente actualizar(Long id, Cliente cliente) {
        clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + id));
        cliente.setIdCliente(id);
        return clienteRepository.save(cliente);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Cliente> buscarPorId(Long id) {
        return clienteRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Cliente> buscarPorCedulaRuc(String cedulaRuc) {
        return clienteRepository.findByCedulaRuc(cedulaRuc);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Cliente> listarActivos() {
        return clienteRepository.findByActivoTrue();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Cliente> buscarPorNombre(String nombre) {
        return clienteRepository.findByNombreContainingIgnoreCaseAndActivoTrue(nombre);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Cliente> listarPorTipo(TipoCliente tipo) {
        return clienteRepository.findByTipoClienteAndActivoTrue(tipo);
    }

    @Override
    public Cliente actualizarTipo(Long id, TipoCliente nuevoTipo) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + id));
        cliente.setTipoCliente(nuevoTipo);
        return clienteRepository.save(cliente);
    }

    @Override
    public void eliminar(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + id));
        cliente.setActivo(false);
        clienteRepository.save(cliente);
    }
}
