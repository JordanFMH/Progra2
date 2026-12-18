package com.clase.interfaces.polimorfismo.taller2;

public class TransferenciaBancaria extends MetodoPago {

    private static final double COMISION_FIJA = 1.50;

    public TransferenciaBancaria(String titular, double saldo) {
        super(titular, saldo);
    }

    @Override
    public boolean procesarPago(double monto) {

        if (monto <= 0 || !Double.isFinite(monto)) {
            System.out.println("El monto debe ser mayor a 0.00$");
            return false;
        }

        double total = monto + COMISION_FIJA;

        if (saldoDisponible >= total) {
            saldoDisponible = saldoDisponible - total;
            System.out.println("Transferencia aprobada");
            System.out.println("Titular: " + getTitular());
            System.out.println("Monto: " + monto);
            System.out.println("Comisión: " + COMISION_FIJA);
            System.out.println("Total descontado: " + total);
            System.out.println("Saldo restante: " + saldoDisponible);
            return true;
        } else {
            System.out.println("Transferencia rechazada");
            System.out.println("Saldo insuficiente");
            return false;
        }
    }
}