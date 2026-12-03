package com.clase.interfaces.ejercicio;

public class Main {
	public static void main(String[] args) {
		Canales cliente = new Cliente("Pedro","Lopez","lopez@gmail.com","0991904563","123456",200.50f);
		
		Cliente[][] listadoCliente = new Cliente[4][];
		listadoCliente[0] = new Cliente [2];
		listadoCliente[1] = new Cliente [1];
		listadoCliente[2] = new Cliente [1];  
		listadoCliente[3] = new Cliente [2];
		
		//listadoCliente[0][0] = Canales.canales[0];
	}
}