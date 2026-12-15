package com.clase.interfaces.ejercicio;

public interface Prestable {
	int MAX = 5;
	boolean prestar();
	void devolver();
	String registrar(String nombre, String apellido, int edad);
	static void finalizar() {
		System.out.println("Finalizando entrega de recurso");
	}
}
