package org.uabc;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static org.junit.jupiter.api.Assertions.*;

class PeliculaTest {

    @Test
    void testConstructor() {
        Pelicula pelicula = new Pelicula(
                "El Padrino",
                "Francis Ford Coppola",
                1972,
                "Drama",
                175
        );

        assertEquals("El Padrino", pelicula.getTitulo());
        assertEquals("Francis Ford Coppola", pelicula.getDirector());
        assertEquals(1972, pelicula.getAnioEstreno());
        assertEquals("Drama", pelicula.getGenero());
        assertEquals(175, pelicula.getDuracion());
    }

    @Test
    void testGetInformacion() {
        Pelicula pelicula = new Pelicula(
                "Pulp Fiction",
                "Quentin Tarantino",
                1994,
                "Crimen",
                154
        );

        String informacionEsperada =
                "Título: Pulp Fiction, Director: Quentin Tarantino, "
                        + "Año: 1994, Género: Crimen, Duración: 154 min";

        assertEquals(
                informacionEsperada,
                pelicula.getInformacion()
        );
    }

    @Test
    void testEsClasica() {
        Pelicula peliculaClasica = new Pelicula(
                "Casablanca",
                "Michael Curtiz",
                1942,
                "Romance",
                102
        );

        Pelicula peliculaNoClasica = new Pelicula(
                "Inception",
                "Christopher Nolan",
                2010,
                "Ciencia Ficción",
                148
        );

        assertTrue(peliculaClasica.esClasica());
        assertFalse(peliculaNoClasica.esClasica());
    }

    @Test
    void testLimiteDe25Anios() {
        int anioActual = Year.now().getValue();

        Pelicula exactamente25Anios = new Pelicula(
                "Película límite",
                "Director",
                anioActual - 25,
                "Drama",
                90
        );

        Pelicula masDe25Anios = new Pelicula(
                "Película clásica",
                "Director",
                anioActual - 26,
                "Drama",
                90
        );

        assertFalse(exactamente25Anios.esClasica());
        assertTrue(masDe25Anios.esClasica());
    }

    @Test
    void testToString() {
        Pelicula pelicula = new Pelicula(
                "Matrix",
                "Hermanas Wachowski",
                1999,
                "Ciencia Ficción",
                136
        );

        String resultado = pelicula.toString();

        assertTrue(resultado.contains("Matrix"));
        assertTrue(resultado.contains("1999"));
    }
}