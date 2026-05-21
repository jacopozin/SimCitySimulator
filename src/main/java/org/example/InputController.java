<<<<<<< HEAD:src/main/java/org/example/InputController.java
package org.example;


import org.example.city.CityClass;
=======

import enum_holder.CityInstantationType;
import city_elements.CityState;
>>>>>>> main:org/example/InputController.java

public class InputController
{
    //private CityClass city;
    public static GameState game_state;

    public InputController(JavaFXView _javaFX_view, CityState _city_state)
    {
        System.out.println("InputController initialized");
    }

    public void onNewGameClicked()
    {
        if(game_state == null)
        {
            System.out.println("New Game Started");

            game_state = new GameState(CityInstantationType.NEW_GAME);
        }
    }

    public void onLoadGameClicked()
    {
        if(game_state == null)
        {
            System.out.println("Loading Game");

            game_state = new GameState(CityInstantationType.LOAD_GAME);
        }
    }
}
