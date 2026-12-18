package com.clase.interfaces.polimorfismo.taller2;

public interface Reembolsable {

    boolean reembolsar(double monto);

    default void mostrarPoliticaReembolso() {
        System.out.println("Política de reembolso:");
        System.out.println("Se permiten reembolsos dentro de 30 días.");
    }
}