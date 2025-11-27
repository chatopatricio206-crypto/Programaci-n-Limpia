package uni1a;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SerieDeTV extends ContenidoAudiovisual {
    private String creador;
    private List<Temporada> temporadas = new ArrayList<>();

    public SerieDeTV(String titulo, int duracionEnMinutos, String genero, String creador) {
        super(titulo, duracionEnMinutos, genero);
        this.creador = creador;
    }

    public String getCreador() { return creador; }
    public List<Temporada> getTemporadas() { return temporadas; }
    public void addTemporada(Temporada t) { if (t != null && !temporadas.contains(t)) temporadas.add(t); }

    @Override public String toString() { return "Serie: " + getTitulo() + " - " + creador; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SerieDeTV s = (SerieDeTV) o;
        return Objects.equals(getTitulo(), s.getTitulo());
    }
    @Override public int hashCode() { return Objects.hash(getTitulo()); }
}
