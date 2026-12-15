package com.clase.interfaces.ejercicio;

public class RecursoDigital extends Recurso implements Prestable, Descargable{
	private String formato;
	private double tamanoMb;

	@Override
	public void mostrarFichaTecnica() {
		System.out.println(Descargable.MAX);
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

	@Override
	public void registrar() {
		System.out.println("Registrando usuario");
		
	}

	@Override
	public String registrar(String nombre, String apellido, int edad) {
		return null;
	}
	
}