package com.clase.interfaces.taller2;

public class Revista extends Recurso implements Prestable {

    private String mes;
    private int edicion;

    public Revista(String id, String titulo,String mes, int edicion) {
        super(id, titulo);
        setMes(mes);
        setEdicion(edicion);
    }

    public String getMes() {
        return mes;
    }

    public void setMes(String mes) {
        if (mes != null && !mes.trim().isEmpty()) {
            this.mes = mes;
        } else {
            this.mes = "Desconocido";
            System.out.println("Mes incorrecto");
        }
    }

    public int getEdicion() {
        return edicion;
    }

    public void setEdicion(int edicion) {
        if (edicion > 0) {
            this.edicion = edicion;
        } else {
            this.edicion = 1;
            System.out.println("Edicion incorrecta");
        }
    }

    @Override
    public boolean prestar() {

        if (isDisponible()) {
            setDisponible(false);
            System.out.println("Revista prestada: " + getTitulo());
            return true;

        } else {
            System.out.println("La revista no esta disponible");
            return false;
        }
    }

    @Override
    public void devolver() {
        if (!isDisponible()) {
            setDisponible(true);
            System.out.println( "Revista devuelta: " + getTitulo());
        } else {
            System.out.println( "La revista ya estaba disponible");
        }
    }

    @Override
    public void mostrarFichaTecnica() {
        System.out.println("----- REVISTA -----");
        System.out.println("ID: " + getId());
        System.out.println("Titulo: " + getTitulo());
        System.out.println("Mes: " + mes);
        System.out.println("Edicion: " + edicion);
        System.out.println("Disponible: " + isDisponible());
    }
}