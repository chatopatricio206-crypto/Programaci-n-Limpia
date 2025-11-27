package uni1a;

public abstract class ContenidoAudiovisual {
    private String titulo;
    private int anio;
    private String genero;

    public ContenidoAudiovisual(String titulo, int anio, String genero) {
        this.titulo = titulo;
        this.anio = anio;
        this.genero = genero;
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public int getAnio() { return anio; }

    public String getGenero() { return genero; }

    @Override
    public String toString() {
        return String.format("%s (%d) - %s", titulo, anio, genero);
    }
}
