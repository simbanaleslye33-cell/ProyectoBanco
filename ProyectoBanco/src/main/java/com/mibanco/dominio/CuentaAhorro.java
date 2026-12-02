package com.mibanco.dominio;


public class CuentaAhorro extends Cuenta {
    public static final double TASA_INTERES = 0.05;
    private double montoInteres;

    public CuentaAhorro(double balance) {
        super(balance);
        this.montoInteres = 0.0;
    }

    public CuentaAhorro(double balance, double montoInteres) {
        this(balance);
        this.montoInteres = montoInteres;
    }

    public double getMontoInteres() {
        return montoInteres;
    }

    public double calculoInteres() {
        this.montoInteres += (this.balance * TASA_INTERES);
        return this.montoInteres;
    }

    @Override
    public boolean deposito(double monto) {
        if (monto >= 1) {
            this.balance += monto;
            return true;
        }
        return false;
    }

    @Override
    public boolean retiro(double monto) {
        if (monto > 0 && monto <= this.balance) {
            this.balance -= monto;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Cuenta de Ahorro: [saldo actual : " + String.format("%.2f", this.balance) + "] [interes: " + String.format("%.2f", this.montoInteres) + "]";
    }
}