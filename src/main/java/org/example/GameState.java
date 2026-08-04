package org.example;

import org.example.city.CityState;
import org.example.enums.ModelState;
import org.example.grid.Cell;

public class GameState {

    private static ModelState model_state = ModelState.NOT_STARTED;
    private static CityState city_state;

    public GameState()
    {
        System.out.println("game state initialized");
    }

    public void newGame()
    {

    }

    public void loadGame()
    {
        /*if(city_state == null)
        {
            //BLABLABLA
            city_state = new CityState();
            System.out.println("scrivile scemo coglione bastardo imbecille testa di cazzooo");
        }*/
    }

    public void quitGame()
    {

    }

    public boolean StartTheGame(String str)
    {
        int widthAndHeight = inputStringToInt(str);
        if(city_state == null)
        {
            city_state = new CityState(widthAndHeight);
            model_state = ModelState.PLAYING;
            System.out.println(widthAndHeight);

            return true;
        }

        return false;
    }

    public int getCitySize()
    {
        return city_state.getSize();
    }

    public Cell[][] getAllCells()
    {
        return city_state.getAllCells();
    }



    public void update()
    {

    }



    private int inputStringToInt(String str)
    {
        String wanted = "0123456789";
        String temp = "";
        for(int i = 0; i < str.length(); i ++)
        {
            for(int j = 0; j < wanted.length(); j ++)
            {
                if(str.charAt(i) == wanted.charAt(j))
                {
                    temp += str.charAt(i);
                    break;
                }
            }
        }

        if(temp.isEmpty())
        {
            return -1;
        }

        return Integer.parseInt(temp);
    }
}
