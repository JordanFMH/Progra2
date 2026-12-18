package com.clase.interfaces.polimorfismo.taller2;

public class TarjetaCredito extends MetodoPago implements Reembolsable {

    private double limiteCredito;

    public TarjetaCredito(String titular, double saldo, double limite) {
        super(titular, saldo);
        this.limiteCredito = limite;
    }

    @Override
    public boolean procesarPago(double monto) {

        if (monto <= 0 || !Double.isFinite(monto)) {
            System.out.println("El monto debe ser mayor a 0.00$");
            return false;
        }

        double disponible = saldoDisponible + limiteCredito;

        if (monto <= disponible) {
            saldoDisponible = saldoDisponible - monto;
            System.out.println("Pago aprobado");
            System.out.println("Titular: " + getTitular());
            System.out.printf("Monto pagado: %.2f%n", monto);
            System.out.println("Saldo restante: " + saldoDisponible);
            return true;
        } else {
            System.out.println("Pago rechazado");
            System.out.println("Límite de crédito superado");
            return false;
        }
    }

    @Override
    public boolean reembolsar(double monto) {

        if (monto > 0 && Double.isFinite(monto)) {
            saldoDisponible = saldoDisponible + monto;
            System.out.println("Reembolso realizado correctamente");
            System.out.println("Monto reembolsado: " + monto);
            System.out.println("Saldo actualizado: " + saldoDisponible);
            return true;
        } else {
            System.out.println("Monto de reembolso inválido");
            return false;
        }
    }

    public double getLimiteCredito() {
        return this.limiteCredito;
    }
}