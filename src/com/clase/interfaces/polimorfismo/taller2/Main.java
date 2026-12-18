package com.clase.interfaces.polimorfismo.taller2;

public class Main {

    public static void main(String[] args) {

        MetodoPago[] metodos = new MetodoPago[2];
        metodos[0] = new TarjetaCredito("Jose", 485.23, 500.00);
        metodos[1] = new TransferenciaBancaria("Luis", 300.00);

        System.out.println("\n===== PROCESAMIENTO DE PAGOS =====");

        for (MetodoPago mp : metodos) {
            System.out.println("\nTitular: " + mp.getTitular());
            mp.procesarPago(100.00);
        }

        System.out.println("\n===== PAGOS MULTIMONEDA =====");
        metodos[0].procesarPago(50.00, "EUR");
        metodos[1].procesarPago(100.00, "MXN");
        System.out.println("\n===== REEMBOLSOS =====");

        for (MetodoPago mp : metodos) {
            if (mp instanceof Reembolsable) {
                Reembolsable r = (Reembolsable) mp;
                r.mostrarPoliticaReembolso();
                r.reembolsar(50.00);
            } else {
                System.out.println("El método de pago de " + mp.getTitular() + " no permite reembolsos.");
            }
        }
        System.out.println("\n===== AUDITORÍA =====");
        System.out.println("Total de métodos creados: "+MetodoPago.totalMetodosCreados);
    }
}