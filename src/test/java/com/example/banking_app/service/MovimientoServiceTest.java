package com.example.banking_app.service;

import com.example.banking_app.entity.Cuenta;
import com.example.banking_app.entity.Movimiento;
import com.example.banking_app.repository.CuentaRepository;
import com.example.banking_app.repository.MovimientoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest // Usa base de datos H2 en memoria automáticamente
public class MovimientoServiceTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private MovimientoRepository movimientoRepository;

    @Autowired
    private CuentaRepository cuentaRepository;

    @Test
    void testRegistrarMovimientoYActualizarSaldo() {
        // 1️⃣ Crear una cuenta simulada
        Cuenta cuenta = new Cuenta();
        cuenta.setNumeroCuenta("999999");
        cuenta.setTipoCuenta("Ahorro");
        cuenta.setSaldoInicial(1000.0);
        cuenta.setEstado(true);
        entityManager.persist(cuenta);

        // 2️⃣ Crear un movimiento (depósito de 200)
        Movimiento movimiento = new Movimiento();
        movimiento.setCuenta(cuenta);
        movimiento.setTipoMovimiento("DEPOSITO");
        movimiento.setValor(200.0);
        movimiento.setFecha(LocalDateTime.now());
        movimiento.setSaldo(cuenta.getSaldoInicial() + movimiento.getValor());
        movimientoRepository.save(movimiento);

        // 3️⃣ Verificar que se haya guardado
        Movimiento guardado = movimientoRepository.findById(movimiento.getId()).orElse(null);
        assertNotNull(guardado);
        assertEquals("DEPOSITO", guardado.getTipoMovimiento());
        assertEquals(1200.0, guardado.getSaldo());

        // 4️⃣ Actualizar saldo de la cuenta y verificar
        cuenta.setSaldoInicial(guardado.getSaldo());
        cuentaRepository.save(cuenta);
        Cuenta cuentaActualizada = cuentaRepository.findById(cuenta.getId()).orElse(null);
        assertNotNull(cuentaActualizada);
        assertEquals(1200.0, cuentaActualizada.getSaldoInicial());
    }
}


