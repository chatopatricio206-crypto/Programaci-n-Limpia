package uni1a;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Investigador {
    private String nombre;
    private String institucion;
    private LocalDate especialidad;
    private List<String> trabajos = new ArrayList<>();

    public Investigador(String nombre, String institucion, LocalDate localDate) {
        this.nombre = nombre;
        this.institucion = institucion;
        this.especialidad = localDate;
    }

    public Investigador(String string, String string2, String string3, String string4) {
		// TODO Auto-generated constructor stub
	}

	public String getNombre() { return nombre; }
    public String getInstitucion() { return institucion; }
    public LocalDate getArea() { return especialidad; }
    public List<String> getTrabajos() { return trabajos; }
    public void addTrabajo(String titulo) {
        if (titulo != null && !titulo.trim().isEmpty() && !trabajos.contains(titulo)) {
            trabajos.add(titulo);
        }
    }
    public String toString() { return nombre + " - " + institucion; }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return false;

    }
    public int hashCode() { return Objects.hash(nombre); }
}
