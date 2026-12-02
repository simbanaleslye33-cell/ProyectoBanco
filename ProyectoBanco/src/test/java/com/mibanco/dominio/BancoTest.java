package com.mibanco.dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BancoTest {
    private Banco banco;

    @BeforeEach
    public void setUp() {
        banco = new Banco("Banco UCE");
    }

    @Test
    public void testSetNombreValidoEInvalido() {
        assertTrue(banco.setNombre("Banco Pichincha"));
        assertEquals("Banco Pichincha", banco.getNombre());

        assertFalse(banco.setNombre(""));
        assertFalse(banco.setNombre(null));
        assertEquals("Banco Pichincha", banco.getNombre());
    }

    @Test
    public void testValidarDuplicadosCliente() {
        Cliente c1 = new Cliente("1711111111", "Ana", "Torres");
        Cliente c2 = new Cliente("1711111111", "Ana", "Torres");
        Cliente c3 = new Cliente("1722222222", "Luis", "Mora");

        assertTrue(banco.agregarCliente(c1));
        assertTrue(banco.validarDuplicados(c2));
        assertFalse(banco.agregarCliente(c2));
        assertTrue(banco.agregarCliente(c3));
        assertEquals(2, banco.getNumClientes());
    }

    @Test
    public void testValidarDuplicadosEmpleado() {
        Empleado e1 = new Empleado(1, "Pedro", "ssn001", 600.00);
        Empleado e2 = new Empleado(1, "Pedro", "ssn001", 600.00);
        Empleado e3 = new Empleado(2, "Sofia", "ssn002", 750.00);

        assertTrue(banco.agregarEmpleado(e1));
        assertTrue(banco.validarDuplicados(e2));
        assertFalse(banco.agregarEmpleado(e2));
        assertTrue(banco.agregarEmpleado(e3));
        assertEquals(2, banco.getNumEmpleados());
    }
}