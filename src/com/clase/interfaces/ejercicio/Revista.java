package com.clase.interfaces.ejercicio;

public class Revista extends Recurso implements Prestable{
	private String mes;
	private int edicion;
	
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
