package com.clase.interfaces.polimorfismo.taller2;

import java.util.UUID;

public abstract class MetodoPago {

    protected String titular;
    protected double saldoDisponible;
    protected final String idAuditoria;

    public static int totalMetodosCreados;

    static {
        totalMetodosCreados = 0;
        System.out.println("[AUDITORÍA SISTEMA] Módulo de Métodos de Pago inicializado formalmente.");
    }

    {
        idAuditoria = "AUD-"+UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        totalMetodosCreados++;
        System.out.println("Método creado: " + totalMetodosCreados);
        System.out.println("ID Auditoría: " + idAuditoria);
    }

    public MetodoPago(String titular, double saldo) {
        this.titular = titular;
        this.saldoDisponible = saldo;
    }

    public abstract boolean procesarPago(double monto);

    public boolean procesarPago(double monto, String moneda) {
        double conversion = 1.00;
        if (moneda.equalsIgnoreCase("EUR")) {
            conversion = 1.10;
        } else if (moneda.equalsIgnoreCase("MXN")) {
            conversion = 0.055;
        }

        double montoConvertido = monto * conversion;
        System.out.println("Moneda: " + moneda);
        System.out.println("Tasa de conversión: " + conversion);
        System.out.printf("Monto convertido a USD: %.2f%n", montoConvertido);
        return procesarPago(montoConvertido);
    }

    public String getTitular() {
        return this.titular;
    }

    public double getSaldoDisponible() {
        return this.saldoDisponible;
    }

    public String getIdAuditoria() {
        return this.idAuditoria;
    }
}