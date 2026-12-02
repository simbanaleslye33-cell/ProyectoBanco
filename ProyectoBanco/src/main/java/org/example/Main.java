package org.example;

import com.mibanco.dominio.*;

public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco("Mi Banco");

//Comparacion (== vs equals) y duplicados

        Cliente c1 = new Cliente("1712345678", "Ana", "Torres");
        Cliente c2 = new Cliente("1712345678", "Ana", "Torres");
        Cliente c3 = new Cliente("1798765432", "Luis", "Mora");

        System.out.println("Cliente c1 == c2 (referencia): " + (c1 == c2));
        System.out.println("Cliente c1.equals(c2) (contenido): " + c1.equals(c2));
        System.out.println("Agregar Cliente 1: " + banco.agregarCliente(c1));
        System.out.println("¿Cliente 2 es duplicado?: " + banco.validarDuplicados(c2));
        System.out.println("Agregar Cliente 2 (duplicado): " + banco.agregarCliente(c2));
        System.out.println("Agregar Cliente 3: " + banco.agregarCliente(c3));

        Empleado e1 = new Empleado(1, "Carlos", "ssn001", 600.00);
        Empleado e2 = new Empleado(1, "Carlos", "ssn001", 600.00);

        System.out.println("\nEmpleado e1 == e2 (referencia): " + (e1 == e2));
        System.out.println("Empleado e1.equals(e2) (contenido): " + e1.equals(e2));
        System.out.println("Agregar Empleado 1: " + banco.agregarEmpleado(e1));
        System.out.println("¿Empleado 2 es duplicado?: " + banco.validarDuplicados(e2));
        System.out.println("Agregar Empleado 2 (duplicado): " + banco.agregarEmpleado(e2));

//Pruebas de cuentas

        CuentaAhorro ahorro = new CuentaAhorro(100.00, 10.00);
        CuentaCorriente corriente = new CuentaCorriente(100.00, 10.00);
        TarjetaCredito tarjeta = new TarjetaCredito(100.00, 1000.00);

        c1.agregarCuenta(ahorro);
        c1.agregarCuenta(corriente);
        c1.agregarCuenta(tarjeta);

        System.out.println(ahorro);
        System.out.println(corriente);
        System.out.println(tarjeta);

//Pruebas de retiro e interes

        System.out.println("Ahorro - Deposito 0.50 (invalido < 1): " + ahorro.deposito(0.50));
        System.out.println("Ahorro - Deposito 50.00 (valido): " + ahorro.deposito(50.00));
        System.out.println("Ahorro - Retiro 200.00 (invalido > saldo): " + ahorro.retiro(200.00));
        System.out.println("Ahorro - Retiro 50.00 (valido): " + ahorro.retiro(50.00));
        ahorro.calculoInteres();
        System.out.println("Estado final -> " + ahorro);

        System.out.println("\nCorriente - Deposito 1.00 (invalido <= 1): " + corriente.deposito(1.00));
        System.out.println("Corriente - Retiro 105.00 (usa saldo + 5 sobregiro): " + corriente.retiro(105.00));
        System.out.println("Tras retiro -> " + corriente);
        System.out.println("Corriente - Deposito 20.00 (repone sobregiro y suma saldo): " + corriente.deposito(20.00));
        System.out.println("Estado final -> " + corriente);

        System.out.println("\nTarjeta - Retiro 150.00: " + tarjeta.retiro(150.00));
        System.out.println("Estado final -> " + tarjeta);
    }
}
