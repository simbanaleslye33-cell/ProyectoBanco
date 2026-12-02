package com.mibanco.dominio;

public class Banco {
    private String nombre;
    private Cliente[] clientes;
    private Empleado[] empleados;
    private int numClientes;
    private int numEmpleados;

    public Banco() {
        this.nombre = "Mi Banco";
        this.clientes = new Cliente[10];
        this.empleados = new Empleado[10];
        this.numClientes = 0;
        this.numEmpleados = 0;
    }

    public Banco(String nombre) {
        this();
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean setNombre(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            return false;
        }
        this.nombre = nombre;
        return true;
    }

    public boolean validarDuplicados(Cliente nuevoCliente) {
        for (int i = 0; i < numClientes; i++) {
            if (clientes[i] != null && clientes[i].equals(nuevoCliente)) {
                return true;
            }
        }
        return false;
    }

    public boolean validarDuplicados(Empleado nuevoEmpleado) {
        for (int i = 0; i < numEmpleados; i++) {
            if (empleados[i] != null && empleados[i].equals(nuevoEmpleado)) {
                return true;
            }
        }
        return false;
    }

    public boolean agregarCliente(Cliente cliente) {
        if (cliente != null && !validarDuplicados(cliente) && numClientes < clientes.length) {
            clientes[numClientes] = cliente;
            numClientes++;
            return true;
        }
        return false;
    }

    public boolean agregarEmpleado(Empleado empleado) {
        if (empleado != null && !validarDuplicados(empleado) && numEmpleados < empleados.length) {
            empleados[numEmpleados] = empleado;
            numEmpleados++;
            return true;
        }
        return false;
    }

    public Cliente[] getClientes() {
        return clientes;
    }

    public Empleado[] getEmpleados() {
        return empleados;
    }

    public int getNumClientes() {
        return numClientes;
    }

    public int getNumEmpleados() {
        return numEmpleados;
    }
}