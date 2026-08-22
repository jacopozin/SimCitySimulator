package org.example.view;

import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;


import javafx.stage.FileChooser;
import org.example.controller.IController;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import org.example.exceptions.GameActionException;

import java.io.File;


public class MenuView
{
    private final SceneNavigator navigator;
    private final IController controller;
    private final SimulationView simulationView;

    private final BorderPane root;

    private final FileChooser loadFileChooser;

    public MenuView(SceneNavigator navigator, IController controller, SimulationView simulationView)
    {
        this.navigator = navigator;
        this.controller = controller;
        this.simulationView = simulationView;

        root = new BorderPane();

        Button newGameButton = new Button("New Game");
        Button loadGameButton = new Button("Load Game");
        Button quitGameButton = new Button("Quit");

        VBox layout = new VBox(10);
        layout.setAlignment(Pos.CENTER);

        layout.getChildren().addAll(
                newGameButton,
                loadGameButton,
                quitGameButton
        );

        root.setCenter(layout);

        loadFileChooser = new FileChooser();
        loadFileChooser.setTitle("Choose a file to load:");

        newGameButton.setOnAction(e -> onNewGameButtonClicked());
        loadGameButton.setOnAction(e -> onLoadGameButtonClicked());
        quitGameButton.setOnAction(e -> onQuitGameButtonClicked());
    }

    public Parent getRoot()
    {
        return root;
    }

    private void onNewGameButtonClicked()
    {
        //navigator.showSimulation();
        System.out.println("NEW GAME");
        navigator.showSimulation();
    }

    private void onLoadGameButtonClicked()
    {
        simulationView.onLoadGameButtonClicked();
        navigator.showSimulation();
    }

    private void onQuitGameButtonClicked()
    {
        System.out.println("QUITTING");
    }
}
