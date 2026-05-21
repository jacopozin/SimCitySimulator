package org.example;

import org.example.city.CityState;
import org.example.enums.CityInstantationType;

public class GameState {

    private static org.example.city.CityState city_state;

    public GameState(CityInstantationType instantiation_type)
    {
        if(city_state == null)
        {
            System.out.println("game state initialized");

            if(instantiation_type == CityInstantationType.NEW_GAME)
            {
                city_state = new CityState();
            }
            else if(instantiation_type == CityInstantationType.LOAD_GAME)
            {
                //BLABLABLA
                System.out.println("scrivile scemo coglione bastardo imbecille testa di cazzooo");
            }

            //ALTRI POSSIBILI SISTEMI, COME AD ESEMPIO TICK E UPDATE
        }
    }
}
