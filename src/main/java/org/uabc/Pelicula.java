package org.uabc;

import java.time.Year;

public class Pelicula {

    private String titulo;
    private String director;
    private int anioEstreno;
    private String genero;
    private int duracion;

    public Pelicula(String titulo, String director, int anioEstreno,
                    String genero, int duracion) {

        this.titulo = titulo;
        this.director = director;
        this.anioEstreno = anioEstreno;
        this.genero = genero;
        this.duracion = duracion;
    }

    public String getInformacion() {
        return "Título: " + titulo
                + ", Director: " + director
                + ", Año: " + anioEstreno
                + ", Género: " + genero
                + ", Duración: " + duracion + " min";
    }

    public boolean esClasica() {
        int anioActual = Year.now().getValue();
        int antiguedad = anioActual - anioEstreno;

        return antiguedad > 25;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDirector() {
        return director;
    }

    public int getAnioEstreno() {
        return anioEstreno;
    }

    public String getGenero() {
        return genero;
    }

    public int getDuracion() {
        return duracion;
    }

    @Override
    public String toString() {
        return getInformacion();
    }
}