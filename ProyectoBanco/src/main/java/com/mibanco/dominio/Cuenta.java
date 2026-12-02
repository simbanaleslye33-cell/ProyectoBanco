package com.mibanco.dominio;

public abstract class Cuenta {
    protected double balance;

    public Cuenta(double inicioBalance) {
        this.balance = inicioBalance;
    }

    public double getBalance() {
        return balance;
    }

    public abstract boolean deposito(double monto);

    public abstract boolean retiro(double monto);
}