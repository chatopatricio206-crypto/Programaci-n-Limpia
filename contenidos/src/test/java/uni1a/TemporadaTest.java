package uni1a;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TemporadaTest {

    @Test
    public void testCrearTemporada() {
        Temporada t = new Temporada(1, 10, "Primera temporada");

        assertEquals(1, t.getNumero());
        assertEquals(10, t.getNumeroEpisodios());
        assertEquals("Primera temporada", t.getDescripcion());
        assertTrue(t.getEpisodios().isEmpty());
    }

    @Test
    public void testAddEpisodio() {
        Temporada t = new Temporada(2, 8, "Segunda temporada");

        t.addEpisodio("Episodio 1");

        assertTrue(t.getEpisodios().contains("Episodio 1"));
        assertEquals(1, t.getEpisodios().size());
    }

    @Test
    public void testAddEpisodioNoDuplica() {
        Temporada t = new Temporada(3, 6, "Tercera temporada");

        t.addEpisodio("Episodio X");
        t.addEpisodio("Episodio X"); // intento de duplicar

        assertEquals(1, t.getEpisodios().size()); // debe mantenerse en 1
    }

    @Test
    public void testAddEpisodioInvalido() {
        Temporada t = new Temporada(4, 12, "Otra temporada");

        t.addEpisodio("");      // vacío
        t.addEpisodio("   ");   // espacios
        t.addEpisodio(null);    // null

        assertTrue(t.getEpisodios().isEmpty()); // no debe añadir nada
    }
}
