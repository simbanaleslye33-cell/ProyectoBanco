package com.mibanco.dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CuentaCorrienteTest {
    private CuentaCorriente cuenta;

    @BeforeEach
    public void setUp() {
        cuenta = new CuentaCorriente(100.00, 10.00);
    }

    @Test
    public void testConstructorUnParametro() {
        CuentaCorriente c = new CuentaCorriente(300.00);
        assertEquals(300.00, c.getBalance());
        assertEquals(0.00, c.getSobregiro());
    }

    @Test
    public void testDepositoValidoEInvalido() {
        assertFalse(cuenta.deposito(1.00));
        assertFalse(cuenta.deposito(-20.00));
        assertEquals(100.00, cuenta.getBalance());

        assertTrue(cuenta.deposito(50.00));
        assertEquals(150.00, cuenta.getBalance());
    }

    @Test
    public void testRetiroSoloBalance() {
        assertTrue(cuenta.retiro(40.00));
        assertEquals(60.00, cuenta.getBalance());
        assertEquals(10.00, cuenta.getSobregiro());
    }

    @Test
    public void testRetiroUsandoTodoBalanceYSobregiro() {
        assertTrue(cuenta.retiro(110.00));
        assertEquals(0.00, cuenta.getBalance());
        assertEquals(0.00, cuenta.getSobregiro());
    }

    @Test
    public void testRetiroExcedeSobregiro() {
        assertFalse(cuenta.retiro(110.01));
        assertEquals(100.00, cuenta.getBalance());
        assertEquals(10.00, cuenta.getSobregiro());
    }

    @Test
    public void testDepositoReponeSobregiro() {
        cuenta.retiro(105.00);
        assertTrue(cuenta.deposito(20.00));
        assertEquals(10.00, cuenta.getSobregiro());
        assertEquals(15.00, cuenta.getBalance());
    }

    @Test
    public void testToString() {
        assertEquals("Cuenta Corriente: [saldo actual : 100.00] [sobregiro: 10.00]", cuenta.toString());
    }
}
