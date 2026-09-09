package org.uabc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CatalogoTest {

    private Catalogo catalogo;
    private Pelicula pelicula1;
    private Pelicula pelicula2;

    @BeforeEach
    void prepararPrueba() {
        catalogo = new Catalogo();

        pelicula1 = new Pelicula(
                "El Señor de los Anillos",
                "Peter Jackson",
                2001,
                "Fantasía",
                178
        );

        pelicula2 = new Pelicula(
                "Forrest Gump",
                "Robert Zemeckis",
                1994,
                "Drama",
                142
        );
    }

    @Test
    void testAgregarPelicula() {
        assertEquals(0, catalogo.getNumeroPeliculas());

        catalogo.agregarPelicula(pelicula1);
        assertEquals(1, catalogo.getNumeroPeliculas());

        catalogo.agregarPelicula(pelicula2);
        assertEquals(2, catalogo.getNumeroPeliculas());
    }

    @Test
    void testGetPeliculas() {
        catalogo.agregarPelicula(pelicula1);
        catalogo.agregarPelicula(pelicula2);

        String listaPeliculas = catalogo.getPeliculas();

        assertTrue(
                listaPeliculas.contains("El Señor de los Anillos")
        );

        assertTrue(
                listaPeliculas.contains("Forrest Gump")
        );

        assertTrue(listaPeliculas.contains("2001"));
        assertTrue(listaPeliculas.contains("1994"));
    }

    @Test
    void testBuscarPeliculaExistente() {
        catalogo.agregarPelicula(pelicula1);
        catalogo.agregarPelicula(pelicula2);

        String resultado =
                catalogo.buscarPeliculaPorTitulo("Forrest Gump");

        assertTrue(resultado.contains("Forrest Gump"));
        assertTrue(resultado.contains("1994"));
    }

    @Test
    void testBuscarPeliculaNoExistente() {
        catalogo.agregarPelicula(pelicula1);

        String resultado =
                catalogo.buscarPeliculaPorTitulo("Titanic");

        assertEquals(
                "No se encontró la película con título: Titanic",
                resultado
        );
    }

    @Test
    void testBusquedaConMinusculas() {
        catalogo.agregarPelicula(pelicula1);

        String resultado =
                catalogo.buscarPeliculaPorTitulo(
                        "el señor de los anillos"
                );

        assertTrue(
                resultado.contains("El Señor de los Anillos")
        );
    }

    @Test
    void testCatalogoVacio() {
        String resultado = catalogo.getPeliculas();

        assertEquals(
                "El catálogo está vacío",
                resultado
        );

        assertEquals(0, catalogo.getNumeroPeliculas());
    }
}