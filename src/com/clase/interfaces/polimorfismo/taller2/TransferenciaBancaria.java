package com.clase.interfaces.polimorfismo.taller2;

public class TransferenciaBancaria extends MetodoPago{
	static double COMISION_FIJA = 1.50;
	
	public TransferenciaBancaria(String titular, double saldo) {
		super(titular, saldo);
	}

	@Override
	public boolean reembolsar(double monto) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void mostrarPoliticaReembolso() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean procesarPago(double monto) {
		// TODO Auto-generated method stub
		return false;
	}
	
}