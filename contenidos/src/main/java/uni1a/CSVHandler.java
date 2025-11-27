package uni1a;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

// Simple CSV handler for reading/writing content lists.
public class CSVHandler {

    // Writes a list of strings as lines to a file
    public static void writeLines(String path, List<String> lines) throws IOException {
        Files.write(Paths.get(path), lines);
    }

    // Reads all lines or returns empty list
    public static List<String> readLines(String path) throws IOException {
        if (!Files.exists(Paths.get(path))) return new ArrayList<>();
        return Files.readAllLines(Paths.get(path));
    }

    // Example: serialize a Pelicula to CSV line: PELICULA;titulo;duracion;genero;director
    public static String peliculaToLine(Pelicula p) {
        return String.join(";",
                "PELICULA",
                escape(p.getTitulo()),
                Integer.toString(p.getDuracionEnMinutos()),
                escape(p.getGenero()),
                escape(p.getDirector())
        );
    }

    // Deserialize simpler form (only basic fields)
    public static Pelicula lineToPelicula(String line) {
        String[] parts = line.split(";", -1);
        if (parts.length < 5) return null;

        return new Pelicula(
                unescape(parts[1]),
                Integer.parseInt(parts[2]),
                unescape(parts[3]),
                unescape(parts[4])
        );
    }

    private static String escape(String s) { return s.replace(";", ","); }
    private static String unescape(String s) { return s; }
}
