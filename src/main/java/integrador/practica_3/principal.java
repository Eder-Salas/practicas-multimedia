package integrador.practica_3;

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
    public void start(Stage escenarioPrincipal) {
        Stage escenario2;

        escenario2 = new Stage();

        escenarioPrincipal.setTitle("Escena Principal");
        escenarioPrincipal.show();

        escenario2.setTitle("Escenario Secundaria");
        escenario2.show();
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
