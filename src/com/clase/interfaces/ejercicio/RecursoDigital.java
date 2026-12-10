package com.clase.interfaces.ejercicio;

public class RecursoDigital extends Recurso implements Prestable, Descargable{
	private String formato;
	private double tamanoMb;
	
	@Override
	public void mostrarFichaTecnica() {

	}

	@Override
	public String generarEnlaceDescarga() {
		return null;
	}

	@Override
	public void descargar() {
		
	}

	@Override
	public boolean prestar() {
		return false;
	}

	@Override
	public void devolver() {
		
	}
}
