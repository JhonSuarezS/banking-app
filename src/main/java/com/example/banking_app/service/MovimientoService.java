package com.example.banking_app.service;

import com.example.banking_app.entity.Cuenta;
import com.example.banking_app.entity.Movimiento;
import com.example.banking_app.exception.InsufficientFundsException;
import com.example.banking_app.repository.CuentaRepository;
import com.example.banking_app.repository.MovimientoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class
MovimientoService {

    private final MovimientoRepository movimientoRepository;
    private final CuentaRepository cuentaRepository;

    public MovimientoService(MovimientoRepository movimientoRepository, CuentaRepository cuentaRepository) {
        this.movimientoRepository = movimientoRepository;
        this.cuentaRepository = cuentaRepository;
    }

    @Transactional
    public Movimiento registrarMovimiento(Long cuentaId, String tipo, Double valor) {
        Cuenta cuenta = cuentaRepository.findById(cuentaId)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));

        double saldoActual = cuenta.getSaldoInicial();
        double nuevoSaldo = saldoActual;

        if (tipo.equalsIgnoreCase("DEPOSITO")) {
            nuevoSaldo += valor;
        } else if (tipo.equalsIgnoreCase("RETIRO")) {
            if (saldoActual < valor) {
                throw new InsufficientFundsException("Saldo insuficiente para realizar el retiro.");
            }
            nuevoSaldo -= valor;
        } else {
            throw new IllegalArgumentException("Tipo de movimiento no válido");
        }

        cuenta.setSaldoInicial(nuevoSaldo);
        cuentaRepository.save(cuenta);

        Movimiento movimiento = new Movimiento();
        movimiento.setCuenta(cuenta);
        movimiento.setFecha(LocalDateTime.now());
        movimiento.setTipoMovimiento(tipo);
        movimiento.setValor(valor);
        movimiento.setSaldo(nuevoSaldo);

        return movimientoRepository.save(movimiento);
    }

    public List<Movimiento> listarMovimientos() {
        return movimientoRepository.findAll();
    }

    public List<Movimiento> movimientosPorCuenta(Long cuentaId) {
        return movimientoRepository.findByCuentaId(cuentaId);
    }
}

