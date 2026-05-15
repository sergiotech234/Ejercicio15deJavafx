package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // Crear botón
        Button boton = new Button("Púlsame");

        // Evento al hacer clic
        boton.setOnAction(e -> {
            System.out.println("Se ha pulsado el botón");
        });

        StackPane root = new StackPane(boton);

        Scene scene = new Scene(root, 300, 200);

        stage.setTitle("Ejemplo Botón JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}