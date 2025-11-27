package uni1a;

import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

public class DocumentalTest {

    @Test
    public void testCrearDocumental() {
        Documental d = new Documental("La Naturaleza", 50, "Ambiental", "Ecosistemas");

        assertEquals("La Naturaleza", d.getTitulo());
        assertEquals("Ambiental", d.getGenero());
        assertEquals("Ecosistemas", d.getTema());
    }

    @Test
    public void testAsignarInvestigador() {
        Documental d = new Documental("Océanos", 60, "Ciencia", "Vida Marina");
        Investigador inv = new Investigador("Dr. Perez", "Biologia", LocalDate.of(1975, 2, 15));

        d.setInvestigador(inv);

        assertEquals(inv, d.getInvestigador()); // Se asigna correctamente
        assertTrue(inv.getTrabajos().contains("Océanos")); // El investigador debe registrar el trabajo
    }

    @Test
    public void testAsignarInvestigadorNulo() {
        Documental d = new Documental("Selvas", 55, "Naturaleza", "Animales");

        d.setInvestigador(null);

        assertNull(d.getInvestigador()); // no explota, se permite null
    }
}
