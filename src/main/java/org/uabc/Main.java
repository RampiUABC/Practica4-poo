package org.uabc;

public class Main {

    public static void main(String[] args) {

        Catalogo catalogo = new Catalogo();

        Pelicula pelicula1 = new Pelicula(
                "El Padrino",
                "Francis Ford Coppola",
                1972,
                "Drama",
                175
        );

        Pelicula pelicula2 = new Pelicula(
                "Inception",
                "Christopher Nolan",
                2010,
                "Ciencia Ficción",
                148
        );

        catalogo.agregarPelicula(pelicula1);
        catalogo.agregarPelicula(pelicula2);

        System.out.println("PELÍCULAS DEL CATÁLOGO");
        System.out.println(catalogo.getPeliculas());

        System.out.println("CANTIDAD DE PELÍCULAS");
        System.out.println(catalogo.getNumeroPeliculas());

        System.out.println("\nBÚSQUEDA DE PELÍCULA");
        System.out.println(
                catalogo.buscarPeliculaPorTitulo("inception")
        );

        System.out.println("\n¿EL PADRINO ES CLÁSICA?");
        System.out.println(pelicula1.esClasica());

        System.out.println("\n¿INCEPTION ES CLÁSICA?");
        System.out.println(pelicula2.esClasica());
    }
}