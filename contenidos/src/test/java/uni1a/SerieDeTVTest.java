package uni1a;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class SerieDeTVTest {

    @Test
    public void testCrearSerie() {
        SerieDeTV s = new SerieDeTV("Breaking Bad", 45, "Drama", "Vince Gilligan");

        assertEquals("Breaking Bad", s.getTitulo());
        assertEquals("Drama", s.getGenero());
        assertEquals("Vince Gilligan", s.getCreador());
    }

    @Test
    public void testAgregarTemporada() {
        SerieDeTV s = new SerieDeTV("Vikings", 50, "Accion", "Michael Hirst");
        Temporada t1 = new Temporada(1, 10, null);

        s.addTemporada(t1);

        assertEquals(1, s.getTemporadas().size());
        assertTrue(s.getTemporadas().contains(t1));
    }

    @Test
    public void testAgregarTemporadaNoDuplica() {
        SerieDeTV s = new SerieDeTV("Dark", 55, "SciFi", "Baran bo Odar");
        Temporada t1 = new Temporada(1, 8, null);

        s.addTemporada(t1);
        s.addTemporada(t1); // Intento duplicado

        assertEquals(1, s.getTemporadas().size()); // NO debe duplicar
    }

    @Test
    public void testAgregarTemporadaNula() {
        SerieDeTV s = new SerieDeTV("Loki", 40, "Fantasia", "Marvel Studios");

        s.addTemporada(null); // no debería fallar ni agregar nada

        assertTrue(s.getTemporadas().isEmpty());
    }
}
