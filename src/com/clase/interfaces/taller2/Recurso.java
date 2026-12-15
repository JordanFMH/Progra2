package com.clase.interfaces.taller2;

public abstract class Recurso {

    private String id;
    private String titulo;
    private boolean disponible;

    public Recurso(String id, String titulo) {
        setId(id);
        setTitulo(titulo);
        this.disponible = true;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id != null && !id.trim().isEmpty()) {
            this.id = id;
        } else {
            this.id = "SIN_ID";
            System.out.println("ID incorrecto");
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo != null && !titulo.trim().isEmpty()) {
            this.titulo = titulo;
        } else {
            this.titulo = "Sin titulo";
            System.out.println("Titulo incorrecto");
        }
    }

    public boolean isDisponible() {
        return disponible;
    }

    protected void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public abstract void mostrarFichaTecnica();
}