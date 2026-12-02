package com.mibanco.dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CuentaAhorroTest {
    private CuentaAhorro cuenta;

    @BeforeEach
    public void setUp() {
        cuenta = new CuentaAhorro(100.00, 10.00);
    }

    @Test
    public void testConstructorUnParametro() {
        CuentaAhorro c = new CuentaAhorro(200.00);
        assertEquals(200.00, c.getBalance());
        assertEquals(0.00, c.getMontoInteres());
    }

    @Test
    public void testConstructorDosParametros() {
        assertEquals(100.00, cuenta.getBalance());
        assertEquals(10.00, cuenta.getMontoInteres());
    }

    @Test
    public void testDepositoValidoLimite() {
        assertTrue(cuenta.deposito(1.00));
        assertEquals(101.00, cuenta.getBalance());
    }

    @Test
    public void testDepositoInvalido() {
        assertFalse(cuenta.deposito(0.99));
        assertFalse(cuenta.deposito(0.00));
        assertFalse(cuenta.deposito(-50.00));
        assertEquals(100.00, cuenta.getBalance());
    }

    @Test
    public void testRetiroValido() {
        assertTrue(cuenta.retiro(100.00));
        assertEquals(0.00, cuenta.getBalance());
    }

    @Test
    public void testRetiroInvalido() {
        assertFalse(cuenta.retiro(100.01));
        assertFalse(cuenta.retiro(0.00));
        assertFalse(cuenta.retiro(-10.00));
        assertEquals(100.00, cuenta.getBalance());
    }

    @Test
    public void testCalculoInteresAcumulado() {
        assertEquals(15.00, cuenta.calculoInteres(), 0.01);
        assertEquals(20.00, cuenta.calculoInteres(), 0.01);
    }

    @Test
    public void testToString() {
        assertEquals("Cuenta de Ahorro: [saldo actual : 100.00] [interes: 10.00]", cuenta.toString());
    }
}