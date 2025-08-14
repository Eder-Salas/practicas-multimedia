package integrador.practica_1;

// Librerias a utilizar
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

// Clase principal
public class principal extends Application {
    // Métodos de la clase principal
    @Override
    public void init() {
        System.out.println("inicia la ejecución del programa");
    }

    @Override
    public void start(Stage primaryStage) {
        Button btn = new Button("oprimir el botón");
        btn.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                System.out.println("Hello World!");
            }
        });

        StackPane root = new StackPane(btn);
        Scene scene = new Scene(root, 700, 400);
        primaryStage.setTitle("Código Base JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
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
