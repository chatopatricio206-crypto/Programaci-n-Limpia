package uni1a;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ConsoleView {
    private MediaController controller;
    private BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

    public ConsoleView(MediaController controller) {
        this.controller = controller;
    }

    public void start() throws IOException {
        boolean running = true;
        while (running) {
            showMenu();
            String opt = in.readLine();
            switch (opt) {
                case "1": showPeliculas(); break;
                case "2": controller.preloadSampleData(); System.out.println("Datos de ejemplo cargados."); break;
                case "3": running = false; break;
                default: System.out.println("Opcion no valida."); break;
            }
        }
    }

    private void showMenu() {
        System.out.println("--- Contenidos Audiovisuales (MVC) ---");
        System.out.println("1) Listar peliculas\n2) Cargar datos de ejemplo\n3) Salir");
        System.out.print("Elija opcion: ");
    }

    private void showPeliculas() {
        System.out.println("Peliculas cargadas:");
        for (Pelicula p : controller.getPeliculas()) {
            System.out.println(" - " + p);
        }
    }
}
