/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TareaUT8;

/**
 *
 * @author Mario
 */

import java.time.LocalDate;

public class Libro {

    private String titulo;
    private String isbn;
    private int numPaginas;
    private int anioPublicacion;
    private String nombreAutor;
    private String apellidoAutor;
    private String sinopsis;
    private boolean prestado;

    public Libro() {
        this.prestado = false;
    }

    public Libro(String titulo, String isbn, int numPaginas, int anioPublicacion,
                 String nombreAutor, String apellidoAutor, String sinopsis, boolean prestado) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.numPaginas = numPaginas;
        this.anioPublicacion = anioPublicacion;
        this.nombreAutor = nombreAutor;
        this.apellidoAutor = apellidoAutor;
        this.sinopsis = sinopsis;
        this.prestado = prestado;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getNumPaginas() {
        return numPaginas;
    }

    public void setNumPaginas(int numPaginas) {
        this.numPaginas = numPaginas;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public String getNombreAutor() {
        return nombreAutor;
    }

    public void setNombreAutor(String nombreAutor) {
        this.nombreAutor = nombreAutor;
    }

    public String getApellidoAutor() {
        return apellidoAutor;
    }

    public void setApellidoAutor(String apellidoAutor) {
        this.apellidoAutor = apellidoAutor;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    public boolean isPrestado() {
        return prestado;
    }

    public void setPrestado(boolean prestado) {
        this.prestado = prestado;
    }

    public int getAnios() {
        int anioActual = LocalDate.now().getYear();
        return anioActual - anioPublicacion;
    }
}


