package com.clase.interfaces.polimorfismo.taller2;

public class Main {

	public static void main(String[] args) {
		MetodoPago mp = new TarjetaCredito("Jose",485.23,500.00);
		mp.procesarPago(50.00);
	}

}