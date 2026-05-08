package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Formulario de Ejemplo");
        GridPane grid = new GridPane();
        grid.setVgap(10);
        grid.setHgap(10);
        Label nombreLabel = new Label("Nombre:");
        TextField nombreField = new TextField();
        grid.add(nombreLabel, 0, 0);
        grid.add(nombreField, 1, 0);
        Label emailLabel = new Label("Correo Electrónico:");
        TextField emailField = new TextField();
        grid.add(emailLabel, 0, 1);
        grid.add(emailField, 1, 1);
        Label contraseñaLabel = new Label("Contraseña:");
        TextField contraseñaField = new TextField();
        grid.add(contraseñaLabel, 0, 2);
        grid.add(contraseñaField, 1, 2);
        Button enviarButton = new Button("Enviar");
        grid.add(enviarButton, 1, 3);
        enviarButton.setOnAction(event -> {
            String nombre = nombreField.getText();
            String email = emailField.getText();
            String contraseña = contraseñaField.getText();
            System.out.println("Nombre: " + nombre);
            System.out.println("Correo Electrónico: " + email);
            System.out.println("Contraseña: "+ contraseña);
        });
        Scene scene = new Scene(grid, 300, 200);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
