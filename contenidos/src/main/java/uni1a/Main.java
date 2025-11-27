package uni1a;

public class Main {
    public static void main(String[] args) {
        MediaController controller = new MediaController();
        ConsoleView view = new ConsoleView(controller);
        try {
            view.start();
        } catch (Exception e) {
            System.err.println("Error en la aplicación: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
