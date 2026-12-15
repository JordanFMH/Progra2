package com.clase.interfaces.taller2;

public class RecursoDigital extends Recurso

	implements Descargable {
		private String formato;
		private double tamanoMb;
		
		public RecursoDigital(String id, String titulo,String formato, double tamanoMb) {
		super(id, titulo);
		setFormato(formato);
		setTamanoMb(tamanoMb);
	}

	public String getFormato() {
		return formato;
	}

	public void setFormato(String formato) {
		if (formato != null && !formato.trim().isEmpty()) {
		    this.formato = formato;
		} else {
		    this.formato = "PDF";
		    System.out.println("Formato incorrecto");
		}
	}
	
	public double getTamanoMb() {
		return tamanoMb;
	}
	
	public void setTamanoMb(double tamanoMb) {	
		if (Double.isFinite(tamanoMb) && tamanoMb > 0) {
		    this.tamanoMb = tamanoMb;
		} else {
		    this.tamanoMb = 1.0;
		    System.out.println("Tamano incorrecto");
		}
	}
	
	@Override
	public String generarEnlaceDescarga() {
		return "https://biblioteca.example/descargar/"+ getId();
	}
	
	@Override
	public void descargar() {
		System.out.println("Descargando: " + getTitulo());
		System.out.println("Enlace: " + generarEnlaceDescarga());
	}
	
	@Override
	public void mostrarFichaTecnica() {
	System.out.println("----- RECURSO DIGITAL -----");
	System.out.println("ID: " + getId());
	System.out.println("Titulo: " + getTitulo());
	System.out.println("Formato: " + formato);
	System.out.println("Tamano: " + tamanoMb + " MB");
	System.out.println("Disponible: " + isDisponible());
	}
}