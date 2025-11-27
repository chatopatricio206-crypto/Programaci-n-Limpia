package uni1a;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Pelicula extends ContenidoAudiovisual {
    private String director;
    private List<Actor> actores = new ArrayList<>();

    public Pelicula(String titulo, int duracionEnMinutos, String genero, String director) {
        super(titulo, duracionEnMinutos, genero);
        this.director = director;
    }

    public String getDirector() { return director; }
    public List<Actor> getActores() { return actores; }

    public void addActor(Actor a) {
        if (a != null && !actores.contains(a)) {
            actores.add(a);
            a.addObra(getTitulo());
        }
    }

    @Override
    public String toString() {
        return "Pelicula: " + getTitulo() + " - " + director;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pelicula p = (Pelicula) o;
        return Objects.equals(getTitulo(), p.getTitulo());
    }
    @Override public int hashCode() { return Objects.hash(getTitulo()); }

	public int getDuracionEnMinutos() {
		// TODO Auto-generated method stub
		return 0;
	}
}
