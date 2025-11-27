package uni1a;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Actor {
    private String nombre;
    private String nacionalidad;
    private LocalDate fechaNacimiento;
    private List<String> filmografia = new ArrayList<>();

    public Actor(String nombre, String nacionalidad, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getNombre() { return nombre; }
    public String getNacionalidad() { return nacionalidad; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public List<String> getFilmografia() { return filmografia; }
    public void addObra(String titulo) {
    	if (titulo != null && !titulo.trim().isEmpty() && !filmografia.contains(titulo)) {
    	    filmografia.add(titulo);
    	}
    }
    public String toString() {
        return nombre + " (" + nacionalidad + ")";
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Actor actor = (Actor) o;
        return Objects.equals(nombre, actor.nombre);
    }
    public int hashCode() { return Objects.hash(nombre); }
}
