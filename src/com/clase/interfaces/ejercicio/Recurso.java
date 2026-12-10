package com.clase.interfaces.ejercicio;

abstract public class Recurso {
	private String id;
	private String titulo;
	private boolean disponible;
	
	public Recurso() {}
	
	public abstract void mostrarFichaTecnica();

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public boolean isDisponible() {
		return disponible;
	}

	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}
	
}