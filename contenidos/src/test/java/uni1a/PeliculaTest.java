package uni1a;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

public class PeliculaTest {

    @Test
    public void testCrearPelicula() {
        Pelicula p = new Pelicula("Prueba", 120, "Accion", "Director X");

        assertEquals("Prueba", p.getTitulo());
        assertEquals("Accion", p.getGenero());
        assertEquals("Director X", p.getDirector());
    }

    @Test
    public void testAddActorActualizaLista() {
        Pelicula p = new Pelicula("Peli A", 100, "Drama", "Dir Y");
        Actor a = new Actor("Carlos", "Ecuador", LocalDate.of(1990, 1, 1));

        p.addActor(a);

        assertTrue(p.getActores().contains(a));  // se añade al elenco
    }

    @Test
    public void testAddActorActualizaFilmografia() {
        Pelicula p = new Pelicula("Peli Importante", 110, "SciFi", "Dir Z");
        Actor a = new Actor("Ana", "Peru", LocalDate.of(1985, 5, 5));

        p.addActor(a);

        // el actor debe tener la película en su filmografía
        assertTrue(a.getFilmografia().contains("Peli Importante"));
    }

    @Test
    public void testAddActorNoDuplica() {
        Pelicula p = new Pelicula("Peli X", 90, "Terror", "Dir W");
        Actor a = new Actor("Luis", "Chile", LocalDate.of(1980, 3, 10));

        p.addActor(a);
        p.addActor(a);  // NO debe duplicarse

        assertEquals(1, p.getActores().size());
    }
}
