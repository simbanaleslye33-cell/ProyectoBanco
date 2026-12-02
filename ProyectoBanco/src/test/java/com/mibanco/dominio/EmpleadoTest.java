package com.mibanco.dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EmpleadoTest {
    private Empleado empleado;

    @BeforeEach
    public void setUp() {
        empleado = new Empleado(2, "Juan", "ssn002", 600.00);
    }

    @Test
    void empleadoDatosValidos() {
        Empleado emp = new Empleado(1, "Ana", "ssn001", 5000.00);
        assertEquals(1, emp.getEmpId());
        assertEquals("Ana", emp.getNombre());
        assertEquals("ssn001", emp.getSsn());
        assertEquals(5000.00, emp.getSalario());
    }

    @Test
    void empleadoDefecto() {
        Empleado emp = new Empleado();
        assertEquals(0, emp.getEmpId());
        assertEquals("sin nombre", emp.getNombre());
        assertEquals("sin ssn", emp.getSsn());
        assertEquals(450.00, emp.getSalario());
    }

    @Test
    public void testSetNombreValidoEInvalido() {
        assertTrue(empleado.setNombre("Pepe"));
        assertEquals("Pepe", empleado.getNombre());

        assertFalse(empleado.setNombre(""));
        assertEquals("Pepe", empleado.getNombre());
    }

    @Test
    public void testSetSalarioValidoEInvalido() {
        assertTrue(empleado.setSalario(450.00));
        assertEquals(450.00, empleado.getSalario());

        assertFalse(empleado.setSalario(449.00));
        assertEquals(450.00, empleado.getSalario());
    }

    @Test
    public void testEqualsEmpleado() {
        Empleado duplicado = new Empleado(2, "Juan", "ssn002", 600.00);
        Empleado diferente = new Empleado(9, "Luis", "ssn999", 800.00);

        assertEquals(empleado, duplicado);
        assertEquals(empleado.hashCode(), duplicado.hashCode());
        assertNotEquals(empleado, diferente);
    }
}
