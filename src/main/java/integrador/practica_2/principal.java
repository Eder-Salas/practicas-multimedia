package integrador.practica_2;

// Librerias a utilizar
import javafx.application.Application;
import javafx.stage.Stage;

// Clase principal
public class principal extends Application {
    // Métodos de la clase principal
    @Override
    public void init() {
        System.out.println("inicia la ejecución del programa");
    }

    @Override
    public void start(Stage escenario) {
        escenario.setTitle("Código Base JavaFX");
        escenario.show();
    }

    @Override
    public void stop() {
        System.out.println("finaliza la ejecución del programa");
    }
    // Ejecucion del programa
    public static void main(String[] args) {
        launch(args);
    }
}
