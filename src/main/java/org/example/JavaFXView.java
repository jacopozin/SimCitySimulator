package org.example;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class JavaFXView {

    private InputController input_controller;
    private Bootstrap bootstrap;
    private GameState game_state;

    public JavaFXView(Stage stage)
    {
        System.out.println("JavaFXView initialized");

        Button button1 = new Button("New Game");
        Button button2 = new Button("Load Game");

        VBox layout = new VBox(10);
        layout.getChildren().addAll(button1, button2);

        Scene scene = new Scene(layout, 800, 600);

        stage.setTitle("Sim City Simulator");
        stage.setScene(scene);
        stage.show();
    }

}
