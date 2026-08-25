package org.example.view;

import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.scene.Scene;

public class SceneNavigator {
    private final Stage stage;
    private Parent menuView;
    private Parent simulationView;

    public SceneNavigator(Stage stage)
    {
        this.stage = stage;
    }

    public Stage getStage()
    {
        return stage;
    }

    public void setScenes(Parent menuView, Parent simulationView) {
        this.menuView = menuView;
        this.simulationView = simulationView;
    }

    public void showMenu() {
        Scene scene = new Scene(menuView, 600, 600);
        stage.setScene(scene);
    }

    public void showSimulation() {
        Scene scene = new Scene(simulationView, 600, 600);
        stage.setScene(scene);
    }
}
