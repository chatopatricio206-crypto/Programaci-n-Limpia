package uni1a;

import java.util.Objects;

public class Documental extends ContenidoAudiovisual {
    private String tema;
    private Investigador investigador;

    public Documental(String titulo, int duracionEnMinutos, String genero, String tema) {
        super(titulo, duracionEnMinutos, genero);
        this.tema = tema;
    }

    public String getTema() { return tema; }
    public Investigador getInvestigador() { return investigador; }
    public void setInvestigador(Investigador i) {
        this.investigador = i;
        if (i != null) i.addTrabajo(getTitulo());
    }

    @Override public String toString() { return "Documental: " + getTitulo() + " - " + tema; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Documental d = (Documental) o;
        return Objects.equals(getTitulo(), d.getTitulo());
    }
    @Override public int hashCode() { return Objects.hash(getTitulo()); }
}
