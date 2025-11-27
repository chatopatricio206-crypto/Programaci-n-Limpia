package uni1a;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Temporada {
    private int numero;
    private int numeroEpisodios;
    private String descripcion;
    private List<String> episodios = new ArrayList<>();

    public Temporada(int numero, int numeroEpisodios, String descripcion) {
        this.numero = numero;
        this.numeroEpisodios = numeroEpisodios;
        this.descripcion = descripcion;
    }

    public int getNumero() { return numero; }
    public int getNumeroEpisodios() { return numeroEpisodios; }
    public String getDescripcion() { return descripcion; }
    public List<String> getEpisodios() { return episodios; }
    public void addEpisodio(String titulo) {
        if (titulo != null && !titulo.trim().isEmpty() && !episodios.contains(titulo)) {
            episodios.add(titulo);
        }
    }

    public String toString() {
        return "Temporada " + numero + " (" + numeroEpisodios + " eps)";
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Temporada t = (Temporada) o;
        return numero == t.numero;
    }
    @Override public int hashCode() { return Objects.hash(numero); }
}
