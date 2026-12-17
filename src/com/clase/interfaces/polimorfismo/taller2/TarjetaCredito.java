package com.clase.interfaces.polimorfismo.taller2;

public class TarjetaCredito extends MetodoPago{
	private double limiteCredito;
	
	public TarjetaCredito(String titular, double saldo, double limite) {
		super(titular, saldo);
		this.limiteCredito = limite;
	}

	@Override
	public boolean procesarPago(double monto) {
		if(monto > 0.00) {
			System.out.println("Monto aprobado");
			double saldo = super.getSaldoDisponible();
			saldo = saldo - monto;
			saldo = super.getSaldoDisponible();
			System.out.println(saldo);
			return true;
		}else {
			System.out.println("El monto no debe ser menor a 0.00$");
			return false;
		}
	}
	
	@Override
	public boolean reembolsar(double monto) {
		return false;
	}

	@Override
	public void mostrarPoliticaReembolso() {
	}
	
	public double getCredito() {
		return this.limiteCredito;
	}
}