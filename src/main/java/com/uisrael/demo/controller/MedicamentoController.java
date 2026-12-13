package com.uisrael.demo.controller;

import com.uisrael.demo.entity.Medicamento;
import com.uisrael.demo.service.MedicamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/medicamentos")
@RequiredArgsConstructor
public class MedicamentoController {

    private final MedicamentoService medicamentoService;

    @GetMapping
    public ResponseEntity<List<Medicamento>> listarTodos() {
        return ResponseEntity.ok(medicamentoService.listarActivos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Medicamento> buscarPorId(@PathVariable Long id) {
        return medicamentoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Medicamento>> buscarPorNombre(
            @RequestParam String nombre) {
        return ResponseEntity.ok(medicamentoService.buscarPorNombre(nombre));
    }

    @GetMapping("/categoria/{idCategoria}")
    public ResponseEntity<List<Medicamento>> listarPorCategoria(
            @PathVariable Long idCategoria) {
        return ResponseEntity.ok(medicamentoService.listarPorCategoria(idCategoria));
    }

    @GetMapping("/por-vencer")
    public ResponseEntity<List<Medicamento>> listarPorVencer() {
        return ResponseEntity.ok(medicamentoService.listarPorVencer());
    }

    @PostMapping
    public ResponseEntity<Medicamento> crear(@RequestBody Medicamento medicamento) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(medicamentoService.guardar(medicamento));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Medicamento> actualizar(@PathVariable Long id,
                                                   @RequestBody Medicamento medicamento) {
        return medicamentoService.buscarPorId(id)
                .map(m -> {
                    medicamento.setIdMedicamento(id);
                    return ResponseEntity.ok(medicamentoService.guardar(medicamento));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        medicamentoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
