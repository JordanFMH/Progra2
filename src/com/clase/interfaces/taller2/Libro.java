package com.clase.interfaces.taller2;

public class Libro extends Recurso implements Prestable {
	
    private String autor;
    private int paginas;

    public Libro(String id, String titulo,String autor, int paginas) {
        super(id, titulo);
        setAutor(autor);
        setPaginas(paginas);
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        if (autor != null && !autor.trim().isEmpty()) {
            this.autor = autor;
        } else {
            this.autor = "Desconocido";
            System.out.println("Autor incorrecto");
        }
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        if (paginas > 0) {
            this.paginas = paginas;
        } else {
            this.paginas = 1;
            System.out.println("Numero de paginas incorrecto");
        }
    }

    @Override
    public boolean prestar() {
        if (isDisponible()) {
            setDisponible(false);
            System.out.println("Libro prestado: " + getTitulo());
            return true;
        } else {
        	System.out.println("El libro no esta disponible");
            return false;
        }
    }

    @Override
    public void devolver() {
        if (!isDisponible()) {
            setDisponible(true);
            System.out.println("Libro devuelto: " + getTitulo());
        } else {
            System.out.println("El libro ya estaba disponible");
        }
    }

    @Override
    public void mostrarFichaTecnica() {
        System.out.println("----- LIBRO -----");
        System.out.println("ID: " + getId());
        System.out.println("Titulo: " + getTitulo());
        System.out.println("Autor: " + autor);
        System.out.println("Paginas: " + paginas);
        System.out.println("Disponible: " + isDisponible());
    }
}