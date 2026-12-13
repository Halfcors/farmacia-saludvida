package com.uisrael.demo.infrastructure.web;

import com.uisrael.demo.application.service.ClienteService;
import com.uisrael.demo.domain.model.Cliente;
import com.uisrael.demo.domain.model.Cliente.TipoCliente;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * HU-006: Registrar cliente
 * HU-007: Segmentar clientes automáticamente
 */
@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @GetMapping
    public ResponseEntity<List<Cliente>> listarActivos() {
        return ResponseEntity.ok(clienteService.listarActivos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id) {
        return clienteService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Cliente>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(clienteService.buscarPorNombre(nombre));
    }

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<Cliente>> listarPorTipo(@PathVariable TipoCliente tipo) {
        return ResponseEntity.ok(clienteService.listarPorTipo(tipo));
    }

    @PostMapping
    public ResponseEntity<Cliente> registrar(@RequestBody Cliente cliente) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(clienteService.registrar(cliente));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar(@PathVariable Long id,
                                               @RequestBody Cliente cliente) {
        return ResponseEntity.ok(clienteService.actualizar(id, cliente));
    }

    @PatchMapping("/{id}/tipo")
    public ResponseEntity<Cliente> actualizarTipo(@PathVariable Long id,
                                                   @RequestParam TipoCliente tipo) {
        return ResponseEntity.ok(clienteService.actualizarTipo(id, tipo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        clienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
