package com.clase.interfaces;

public class Programador extends Empleado implements Estudios{
	String[] lenguajesProgramacion;
	
	@Override
	public void seguirCertifiacion() {
		System.out.println("Estoy certificandome");
	};
}