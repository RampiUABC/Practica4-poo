package org.uabc;

import java.util.ArrayList;

public class Catalogo {

    private ArrayList<Pelicula> peliculas;

    public Catalogo() {
        peliculas = new ArrayList<>();
    }

    public void agregarPelicula(Pelicula pelicula) {
        peliculas.add(pelicula);
    }

    public String getPeliculas() {
        if (peliculas.isEmpty()) {
            return "El catálogo está vacío";
        }

        StringBuilder lista = new StringBuilder();

        for (Pelicula pelicula : peliculas) {
            lista.append(pelicula.toString());
            lista.append(System.lineSeparator());
        }

        return lista.toString();
    }

    public String buscarPeliculaPorTitulo(String titulo) {
        for (Pelicula pelicula : peliculas) {

            if (pelicula.getTitulo().equalsIgnoreCase(titulo)) {
                return pelicula.toString();
            }
        }

        return "No se encontró la película con título: " + titulo;
    }

    public int getNumeroPeliculas() {
        return peliculas.size();
    }

    @Override
    public String toString() {
        return getPeliculas();
    }
}