package com.clase.interfaces.ejercicio;

public class Libro extends Recurso implements Prestable{
	private String autor;
	private int paginas;
	
	@Override
	public void mostrarFichaTecnica() {
		
	}

	@Override
	public boolean prestar() {
		return false;
	}

	@Override
	public void devolver() {
		
	}
}
