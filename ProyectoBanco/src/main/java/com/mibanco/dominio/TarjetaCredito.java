package com.mibanco.dominio;

public class TarjetaCredito extends Cuenta {
    private double cupo;

    public TarjetaCredito(double balance) {
        super(balance);
        this.cupo = 0.0;
    }

    public TarjetaCredito(double balance, double cupo) {
        this(balance);
        this.cupo = cupo;
    }

    public double getCupo() {
        return cupo;
    }

    @Override
    public boolean deposito(double monto) {
        if (monto > 0) {
            this.balance += monto;
            return true;
        }
        return false;
    }

    @Override
    public boolean retiro(double monto) {
        if (monto > 0 && monto <= (this.balance + this.cupo)) {
            this.balance -= monto;
            return true;
        }
        return false;
    }
    @Override
    public String toString() {
        return "TarjetaCredito: [saldo actual : " + String.format("%.2f", this.balance) + "] [cupo: " + String.format("%.2f", this.cupo) + "]";
    }
}
