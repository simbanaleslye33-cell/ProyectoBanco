package com.mibanco.dominio;

public class CuentaCorriente extends Cuenta {
    private double sobregiro;
    private double sobregiroMax;

    public CuentaCorriente(double balance) {
        super(balance);
        this.sobregiro = 0.0;
        this.sobregiroMax = 0.0;
    }

    public CuentaCorriente(double balance, double sobregiro) {
        this(balance);
        this.sobregiro = sobregiro;
        this.sobregiroMax = sobregiro;
    }

    public double getSobregiro() {
        return sobregiro;
    }

    @Override
    public boolean deposito(double monto) {
        if (monto > 1) {
            if (this.sobregiro < this.sobregiroMax) {
                double faltante = this.sobregiroMax - this.sobregiro;
                if (monto >= faltante) {
                    this.sobregiro = this.sobregiroMax;
                    this.balance += (monto - faltante);
                } else {
                    this.sobregiro += monto;
                }
            } else {
                this.balance += monto;
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean retiro(double monto) {
        if (monto > 0 && monto <= (this.balance + this.sobregiro)) {
            if (monto <= this.balance) {
                this.balance -= monto;
            } else {
                double exceso = monto - this.balance;
                this.balance = 0.0;
                this.sobregiro -= exceso;
            }
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Cuenta Corriente: [saldo actual : " + String.format("%.2f", this.balance) + "] [sobregiro: " + String.format("%.2f", this.sobregiro) + "]";
    }
}
