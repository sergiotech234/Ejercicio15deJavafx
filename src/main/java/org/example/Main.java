package org.example;

// Importación de clases necesarias de JavaFX
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

// Clase principal que hereda de Application
public class Main extends Application {

    // Método que inicia la interfaz gráfica
    @Override
    public void start(Stage stage) {

        // Crear un botón con el texto "Púlsame"
        Button boton = new Button("Púlsame");

        // Evento que se ejecuta al hacer clic en el botón
        boton.setOnAction(e -> {

            // Muestra un mensaje en la consola
            System.out.println(
                    "Se ha pulsado el botón"
            );
        });

        // StackPane coloca los elementos uno encima de otro
        // Con un solo elemento, aparece centrado automáticamente
        StackPane root =
                new StackPane(boton);

        // Crear la escena con tamaño 300x200
        Scene scene =
                new Scene(root, 300, 200);

        // Configurar título de la ventana
        stage.setTitle(
                "Ejemplo Botón JavaFX"
        );

        // Asignar escena
        stage.setScene(scene);

        // Mostrar ventana
        stage.show();
    }

    // Método principal que inicia la aplicación
    public static void main(String[] args) {
        launch(args);
    }
}
