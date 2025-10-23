package com.example.banking_app.controller;

import com.example.banking_app.entity.Cliente;
import com.example.banking_app.entity.Cuenta;
import com.example.banking_app.entity.Movimiento;
import com.example.banking_app.repository.ClienteRepository;
import com.example.banking_app.repository.CuentaRepository;
import com.example.banking_app.repository.MovimientoRepository;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    private final ClienteRepository clienteRepository;
    private final CuentaRepository cuentaRepository;
    private final MovimientoRepository movimientoRepository;

    public ReporteController(ClienteRepository clienteRepository, CuentaRepository cuentaRepository, MovimientoRepository movimientoRepository) {
        this.clienteRepository = clienteRepository;
        this.cuentaRepository = cuentaRepository;
        this.movimientoRepository = movimientoRepository;
    }

    @GetMapping
    public ResponseEntity<?> generarReporte(
            @RequestParam Long clienteId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fechaDesde,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fechaHasta
    ) {
        Optional<Cliente> clienteOpt = clienteRepository.findById(clienteId);
        if (clienteOpt.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Cliente no encontrado"));
        }

        Cliente cliente = clienteOpt.get();
        List<Cuenta> cuentas = cuentaRepository.findByClienteId(clienteId);

        List<Map<String, Object>> reporteCuentas = new ArrayList<>();

        for (Cuenta cuenta : cuentas) {
            List<Movimiento> movimientos = movimientoRepository
                    .findByCuentaIdAndFechaBetween(cuenta.getId(), fechaDesde, fechaHasta);

            var movimientosJSON = movimientos.stream()
                    .map(m -> Map.of(
                            "k1", m.getFecha(),
                            "k2", m.getTipoMovimiento(),
                            "k3", m.getValor(),
                            "k4", m.getSaldo()
                    ))
                    .collect(Collectors.toList());

            Map<String, Object> cuentaJson = Map.of(
                    "numeroCuenta", cuenta.getNumeroCuenta(),
                    "tipoCuenta", cuenta.getTipoCuenta(),
                    "saldoInicial", cuenta.getSaldoInicial(),
                    "estado", cuenta.getEstado(),
                    "movimientos", movimientosJSON
            );

            reporteCuentas.add(cuentaJson);
        }

        Map<String, Object> reporteFinal = Map.of(
                "cliente", cliente.getNombre(),
                "identificacion", cliente.getIdentificacion(),
                "reporteDesde", fechaDesde,
                "reporteHasta", fechaHasta,
                "cuentas", reporteCuentas
        );

        return ResponseEntity.ok(reporteFinal);
    }
}
