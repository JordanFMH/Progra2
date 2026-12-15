package com.clase.interfaces.taller2;

public class Biblioteca {

    private Recurso[] inventario;
    private int cantidadRecursos;

    public Biblioteca(int capacidad) {

        if (capacidad <= 0) {
            System.out.println("Capacidad incorrecta, se asignaran 10 espacios");
            capacidad = 10;
        }
        inventario = new Recurso[capacidad];
        cantidadRecursos = 0;
    }

    public void registrarRecurso(Recurso r) {
        if (r == null) {
            System.out.println("Recurso invalido");
            return;
        }
        if (buscarPorId(r.getId()) != null) {
            System.out.println("Ya existe un recurso con ese ID");
            return;
        }

        if (cantidadRecursos < inventario.length) {
            inventario[cantidadRecursos] = r;
            cantidadRecursos++;
            System.out.println("Recurso registrado correctamente");
        } else {
            System.out.println("Inventario lleno");
        }
    }

    public Recurso buscarPorId(String id) {
        if (id == null) {
            return null;
        }

        for (int i = 0; i < cantidadRecursos; i++) {
            if (inventario[i].getId().equals(id)) {
                return inventario[i];
            }
        }
        return null;
    }

    public Recurso[] filtrarPorClase(Class<?> tipo) {

        Recurso[] resultado = new Recurso[cantidadRecursos];
        int contador = 0;

        for (int i = 0; i < cantidadRecursos; i++) {

            if (tipo.isInstance(inventario[i])) {

                resultado[contador] = inventario[i];
                contador++;
            }
        }

        Recurso[] filtrados = new Recurso[contador];

        for (int i = 0; i < contador; i++) {
            filtrados[i] = resultado[i];
        }

        return filtrados;
    }

    public void mostrarInventario() {

        System.out.println("\n===== INVENTARIO DE BIBLIOTECA =====");

        if (cantidadRecursos == 0) {
            System.out.println("No existen recursos registrados");
            return;
        }

        for (int i = 0; i < cantidadRecursos; i++) {
            inventario[i].mostrarFichaTecnica();
            System.out.println();
        }
    }
}