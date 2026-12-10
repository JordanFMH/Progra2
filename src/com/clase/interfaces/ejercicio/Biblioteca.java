package com.clase.interfaces.ejercicio;

public class Biblioteca extends Recurso{
	private Recurso[] inventario = new Recurso[5];
	int count = 0;
	
	void registrarRecurso(Recurso recurso){
		if(count < inventario.length) {
			inventario[count] = recurso;
			this.count++;
		}
	}
	
	Recurso buscarId(String id) {
		for (int i = 0; i < inventario.length; i++) {
			if(inventario[i].getId() == id) {
				return inventario[i];
			}
		}
		return null;
	}
	
	void mostrarInventario(){
		for (int i = 0; i < inventario.length; i++) {
			System.out.println("Recurso id: "+inventario[i].getId());
		}
	}

	@Override
	public void mostrarFichaTecnica() {
		
	}

}