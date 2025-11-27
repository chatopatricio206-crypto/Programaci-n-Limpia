package uni1a;

import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

public class ActorTest {

    @Test
    public void testCrearActor() {
        Actor a = new Actor("Juan Perez", "Ecuador", LocalDate.of(1990, 5, 10));

        assertEquals("Juan Perez", a.getNombre());
        assertEquals("Ecuador", a.getNacionalidad());
        assertEquals(LocalDate.of(1990, 5, 10), a.getFechaNacimiento());
    }

    @Test
    public void testAddObraAgregaTitulo() {
        Actor a = new Actor("Ana Lopez", "Peru", LocalDate.of(1985, 3, 2));
        a.addObra("Matrix");

        assertTrue(a.getFilmografia().contains("Matrix"));
    }

    @Test
    public void testAddObraNoDuplica() {
        Actor a = new Actor("Carlos", "Chile", LocalDate.of(1970, 1, 1));

        a.addObra("Avatar");
        a.addObra("Avatar"); // intenta repetir

        assertEquals(1, a.getFilmografia().size()); // NO debe duplicar
    }

    @Test
    public void testAddObraInvalida() {
        Actor a = new Actor("Luis", "Mexico", LocalDate.of(1980, 10, 5));

        a.addObra("");       // vacío
        a.addObra("   ");    // espacios
        a.addObra(null);     // null

        assertTrue(a.getFilmografia().isEmpty()); // no agrega nada
    }
}
