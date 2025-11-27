package uni1a;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Controller: maneja las colecciones y uso del CSVHandler
public class MediaController {
    private List<Pelicula> peliculas = new ArrayList<>();
    private List<SerieDeTV> series = new ArrayList<>();
    private List<Documental> documentales = new ArrayList<>();

    public void addPelicula(Pelicula p) { if (p != null) peliculas.add(p); }
    public void addSerie(SerieDeTV s) { if (s != null) series.add(s); }
    public void addDocumental(Documental d) { if (d != null) documentales.add(d); }

    public List<Pelicula> getPeliculas() { return peliculas; }
    public List<SerieDeTV> getSeries() { return series; }
    public List<Documental> getDocumentales() { return documentales; }

    // Example persistence methods using CSVHandler (basic demonstration)
    public void savePeliculas(String path) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Pelicula p : peliculas) lines.add(CSVHandler.peliculaToLine(p));
        CSVHandler.writeLines(path, lines);
    }

    public void loadPeliculas(String path) throws IOException {
        peliculas.clear();
        for (String line : CSVHandler.readLines(path)) {
            if (line.startsWith("PELICULA;")) {
                Pelicula p = CSVHandler.lineToPelicula(line);
                if (p != null) peliculas.add(p);
            }
        }
    }

    // small demo helper to preload sample data
    public void preloadSampleData() {
        Pelicula p = new Pelicula("La prueba", 120, "Drama", "Ana Perez");
        Actor a = new Actor("Carlos Ruiz", "Ecuador", LocalDate.of(1990,1,1));
        p.addActor(a);
        addPelicula(p);

        SerieDeTV s = new SerieDeTV("Serie X", 45, "Ficcion", "Equipo Y");
        Temporada t1 = new Temporada(1,10,"Temporada inicial");
        t1.addEpisodio("Episodio 1");
        s.addTemporada(t1);
        addSerie(s);

        Documental d = new Documental("Naturaleza Viva", 60, "Docu", "Ecosistemas");
        Investigador inv = new Investigador(
        	    "Dra. López",
        	    "Ecuador",
        	    "Universidad X",
        	    "Biología"
        	);

        d.setInvestigador(inv);
        addDocumental(d);
    }
}
