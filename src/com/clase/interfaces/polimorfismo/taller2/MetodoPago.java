package com.clase.interfaces.polimorfismo.taller2;

public abstract class MetodoPago implements Reembolsable{
	private String titular;
	private double saldoDisponible;
	static final String idAuditoria = "AUD-7F2A9C1E";
	static int totalMetodosCreados;
	static {
		System.out.println("[AUDITORÍA SISTEMA] Módulo de Métodos de Pago inicializado formalmente.");
	}

	public MetodoPago(String titular, double saldo) {
		this.titular = titular;
		this.saldoDisponible = saldo;
	}
	
	public abstract boolean procesarPago(double monto);
	
	public boolean procesarPago(double monto, String moneda) {
		return true;
	}
	public String getTitular() {
		return this.titular;
	}
	
	public double getSaldoDisponible() {
		return this.saldoDisponible;
	}
}