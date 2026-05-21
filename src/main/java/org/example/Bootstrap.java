package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Bootstrap extends Application {

    @Override
    public void start(Stage stage)
    {
        System.out.println("JavaFXAdapter initialized");

        Button button1 = new Button("New Game");
        Button button2 = new Button("Load Game");

        VBox layout = new VBox(10);
        layout.getChildren().addAll(button1, button2);

        Scene scene = new Scene(layout, 800, 600);

        stage.setTitle("Sim City Simulator");
        stage.setScene(scene);
        stage.show();

        //SISTEMARE
        //InputController controller = new InputController();
        //button1.setOnAction(e -> controller.onNewGameClicked());
    }
}

/*
private InputController controller;

controller = new InputController();
button1.setOnAction(e -> controller.onNewGameClicked());
button2.setOnAction(e -> controller.onLoadGameClicked());
 */
