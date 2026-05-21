
package org.example;

import org.example.city.CityClass;
import org.example.city.CityState;
import org.example.enums.CityInstantationType;

public class InputController
{
    //private CityClass city;
    public static GameState game_state;

    public InputController(JavaFXView javaView, CityState cityState)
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
