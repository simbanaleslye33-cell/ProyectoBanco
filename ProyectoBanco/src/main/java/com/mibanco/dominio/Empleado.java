package com.mibanco.dominio;

import java.util.Objects;

public class Empleado {
    private int empId;
    private String nombre;
    private String ssn;
    private double salario;

    public Empleado() {
        this.empId = 0;
        this.nombre = "sin nombre";
        this.ssn = "sin ssn";
        this.salario = 450.00;
    }

    public Empleado(int empId, String nombre, String ssn, double salario) {
        this();
        this.empId = empId;
        this.nombre = nombre;
        this.ssn = ssn;
        this.salario = salario;
    }

    public int getEmpId() {
        return empId;
    }

    public boolean setEmpId(int empId) {
        if (empId > 0) {
            this.empId = empId;
            return true;
        }
        return false;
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

    public String getSsn() {
        return ssn;
    }

    public boolean setSsn(String ssn) {
        if (ssn == null || ssn.isEmpty()) {
            return false;
        }
        this.ssn = ssn;
        return true;
    }

    public double getSalario() {
        return salario;
    }

    public boolean setSalario(double salario) {
        if (salario < 450.00) {
            return false;
        }
        this.salario = salario;
        return true;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Empleado otro = (Empleado) obj;
        return this.empId == otro.empId || Objects.equals(this.ssn, otro.ssn);
    }

    @Override
    public String toString() {
        return "Empleado [empId=" + empId + ", nombre=" + nombre + ", ssn=" + ssn + ", salario=" + salario + "]";
    }
}