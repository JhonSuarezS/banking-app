package com.example.banking_app.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void testCrearClienteYVerificarDatos() {
        Cliente cliente = new Cliente();
        cliente.setNombre("José Lema");
        cliente.setGenero("Masculino");
        cliente.setEdad(30);
        cliente.setIdentificacion("123456");
        cliente.setDireccion("Otavalo SN");
        cliente.setTelefono("098254785");
        cliente.setClienteId("CLI001");
        cliente.setContrasena("1234");
        cliente.setEstado(true);

        assertEquals("José Lema", cliente.getNombre());
        assertEquals("Masculino", cliente.getGenero());
        assertEquals(30, cliente.getEdad());
        assertEquals("123456", cliente.getIdentificacion());
        assertEquals("Otavalo SN", cliente.getDireccion());
        assertEquals("098254785", cliente.getTelefono());
        assertEquals("CLI001", cliente.getClienteId());
        assertEquals("1234", cliente.getContrasena());
        assertTrue(cliente.getEstado());
    }
}