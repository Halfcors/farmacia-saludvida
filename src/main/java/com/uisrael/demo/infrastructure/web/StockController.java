package com.uisrael.demo.infrastructure.web;

import com.uisrael.demo.application.service.StockService;
import com.uisrael.demo.domain.model.Stock;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * HU-004: Registrar stock por farmacia
 * HU-005: Consultar disponibilidad entre farmacias
 */
@RestController
@RequestMapping("/api/stock")
@RequiredArgsConstructor
public class StockController {

    private final StockService stockService;

    @GetMapping("/farmacia/{idFarmacia}")
    public ResponseEntity<List<Stock>> listarPorFarmacia(@PathVariable Long idFarmacia) {
        return ResponseEntity.ok(stockService.listarPorFarmacia(idFarmacia));
    }

    @GetMapping("/disponibilidad/{idMedicamento}")
    public ResponseEntity<List<Stock>> consultarDisponibilidadEnRed(@PathVariable Long idMedicamento) {
        return ResponseEntity.ok(stockService.consultarDisponibilidadEnRed(idMedicamento));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Stock> buscarPorId(@PathVariable Long id) {
        return stockService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Stock> registrar(@RequestBody Stock stock) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(stockService.registrar(stock));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Stock> actualizar(@PathVariable Long id, @RequestBody Stock stock) {
        return ResponseEntity.ok(stockService.actualizar(id, stock));
    }

    @PatchMapping("/ajustar")
    public ResponseEntity<Void> actualizarCantidad(@RequestParam Long idMedicamento,
                                                    @RequestParam Long idFarmacia,
                                                    @RequestParam int cantidad) {
        stockService.actualizarCantidad(idMedicamento, idFarmacia, cantidad);
        return ResponseEntity.ok().build();
    }
}
