package com.mibanco.dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TarjetaCreditoTest {
    private TarjetaCredito tarjeta;

    @BeforeEach
    public void setUp() {
        tarjeta = new TarjetaCredito(100.00, 1000.00);
    }

    @Test
    public void testDepositoYRetiro() {
        assertTrue(tarjeta.deposito(50.00));
        assertEquals(150.00, tarjeta.getBalance());

        assertTrue(tarjeta.retiro(200.00));
        assertEquals(-50.00, tarjeta.getBalance());

        assertFalse(tarjeta.retiro(2000.00));
    }

    @Test
    public void testToString() {
        assertEquals("TarjetaCredito: [saldo actual : 100.00] [cupo: 1000.00]", tarjeta.toString());
    }
}