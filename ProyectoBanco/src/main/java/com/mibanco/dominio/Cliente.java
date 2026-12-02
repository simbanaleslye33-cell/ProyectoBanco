package com.mibanco.dominio;

import java.util.Objects;

public class Cliente {
    private String cedula;
    private String nombre;
    private String apellido;
    private Cuenta[] cuentas;
    private int numCuentas;

    public Cliente() {
        this.cedula = "sin cedula";
        this.nombre = "sin nombre";
        this.apellido = "sin apellido";
        this.cuentas = new Cuenta[10];
        this.numCuentas = 0;
    }

    public Cliente(String cedula, String nombre, String apellido) {
        this();
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public String getCedula() {
        return cedula;
    }

    public boolean setCedula(String cedula) {
        if (cedula == null || cedula.isEmpty()) {
            return false;
        }
        this.cedula = cedula;
        return true;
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

    public String getApellido() {
        return apellido;
    }

    public boolean setApellido(String apellido) {
        if (apellido == null || apellido.isEmpty()) {
            return false;
        }
        this.apellido = apellido;
        return true;
    }

    public Cuenta[] getCuentas() {
        return cuentas;
    }

    public int getNumCuentas() {
        return numCuentas;
    }

    public boolean agregarCuenta(Cuenta cuenta) {
        if (cuenta != null && numCuentas < cuentas.length) {
            this.cuentas[numCuentas] = cuenta;
            numCuentas++;
            return true;
        }
        return false;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Cliente otro = (Cliente) obj;
        return Objects.equals(this.cedula, otro.cedula);
    }

    @Override
    public String toString() {
        return "Cliente [cedula=" + cedula + ", nombre=" + nombre + " " + apellido + "]";
    }
}