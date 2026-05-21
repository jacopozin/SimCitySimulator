<<<<<<< HEAD:src/main/java/org/example/Bootstrap.java
package org.example;
=======

import city_elements.CityState;
>>>>>>> main:org/example/JavaFXAdapter.java

import javafx.application.Application;
import javafx.stage.Stage;

<<<<<<< HEAD:src/main/java/org/example/Bootstrap.java
public class Bootstrap extends Application {
=======
public class JavaFXAdapter extends Application
{
    private InputController input_controller;
    private JavaFXView javaFX_view;
    private CityState city_state;
>>>>>>> main:org/example/JavaFXAdapter.java

    @Override
    public void start(Stage stage)
    {
        System.out.println("JavaFXAdapter initialized");

        // MODEL
        city_state = new CityState();

        // VIEW
        javaFX_view = new JavaFXView(stage);

        // CONTROLLER
        input_controller = new InputController(javaFX_view, city_state);
    }
}

/*
private InputController controller;

controller = new InputController();
button1.setOnAction(e -> controller.onNewGameClicked());
button2.setOnAction(e -> controller.onLoadGameClicked());
 */
