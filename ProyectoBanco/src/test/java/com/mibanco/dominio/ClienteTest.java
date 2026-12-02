package com.mibanco.dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClienteTest {
    private Cliente cliente;

    @BeforeEach
    public void setUp() {
        cliente = new Cliente("1723456789", "Juan", "Perez");
    }

    @Test
    public void testConstructorPorDefecto() {
        Cliente c = new Cliente();
        assertEquals("sin cedula", c.getCedula());
        assertEquals("sin nombre", c.getNombre());
        assertEquals("sin apellido", c.getApellido());
    }

    @Test
    public void testSettersValidosEInvalidos() {
        assertTrue(cliente.setNombre("Carlos"));
        assertEquals("Carlos", cliente.getNombre());

        assertFalse(cliente.setNombre(""));
        assertFalse(cliente.setNombre(null));
        assertEquals("Carlos", cliente.getNombre());
    }

    @Test
    public void testAgregarCuentas() {
        assertTrue(cliente.agregarCuenta(new CuentaAhorro(100.00)));
        assertTrue(cliente.agregarCuenta(new CuentaCorriente(200.00, 50.00)));
        assertTrue(cliente.agregarCuenta(new TarjetaCredito(0.00, 1000.00)));
        assertEquals(3, cliente.getNumCuentas());
    }

    @Test
    public void testEqualsCliente() {
        Cliente mismoCliente = new Cliente("1723456789", "Juan", "Perez");
        Cliente otroCliente = new Cliente("0987654321", "Maria", "Gomez");

        assertEquals(cliente, mismoCliente);
        assertEquals(cliente.hashCode(), mismoCliente.hashCode());
        assertNotEquals(cliente, otroCliente);
    }
}
