package com.example.banking_app.controller;

import com.example.banking_app.entity.Movimiento;
import com.example.banking_app.service.MovimientoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movimientos")
public class MovimientoController {

    private final MovimientoService movimientoService;

    public MovimientoController(MovimientoService movimientoService) {
        this.movimientoService = movimientoService;
    }

    @GetMapping
    public ResponseEntity<List<Movimiento>> listarMovimientos() {
        return ResponseEntity.ok(movimientoService.listarMovimientos());
    }

    @PostMapping("/registrar")
    public ResponseEntity<Movimiento> registrarMovimiento(
            @RequestParam Long cuentaId,
            @RequestParam String tipo,
            @RequestParam Double valor) {

        Movimiento movimiento = movimientoService.registrarMovimiento(cuentaId, tipo, valor);
        return ResponseEntity.ok(movimiento);
    }

    @GetMapping("/cuenta/{cuentaId}")
    public ResponseEntity<List<Movimiento>> movimientosPorCuenta(@PathVariable Long cuentaId) {
        return ResponseEntity.ok(movimientoService.movimientosPorCuenta(cuentaId));
    }
}

