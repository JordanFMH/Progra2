package com.clase.interfaces.taller2;

public class Main {
	public static void main(String[] args) {
		Biblioteca miBiblioteca = new Biblioteca(50);
		
		Recurso libro1 = new Libro("L001", "Cien años de soledad", "Gabriel García Márquez", 471);
		Recurso revista1 = new Revista("R001", "National Geographic", "Mayo",245);
		Recurso digital1 = new RecursoDigital("D001", "Patrones de Diseño", "PDF",12.5);
		
		miBiblioteca.registrarRecurso(libro1);
		miBiblioteca.registrarRecurso(revista1);
		miBiblioteca.registrarRecurso(digital1);
		
		if (libro1 instanceof Prestable p) {
			p.prestar();
		}
		
		miBiblioteca.mostrarInventario();
		
		Recurso[] revistas = miBiblioteca.filtrarPorClase(Recurso.class);
		
		System.out.println("\nBuscando recurso L001...");
		Recurso encontrado = miBiblioteca.buscarPorId("L001");
		if (encontrado != null) {
		System.out.println("Resultado de búsqueda: " +
		encontrado.getTitulo());
		}
	}
}