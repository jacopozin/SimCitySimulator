package org.example;

import org.example.city.CityState;
import org.example.enums.ModelState;
import org.example.grid.Cell;
import org.example.saving.SavingSystem;

import java.io.IOException;

public class GameState {

    private static ModelState modelState = ModelState.NOT_STARTED;
    private static CityState cityState;
    private SavingSystem savingSystem;

    private final SavingSystem savingAndLoading;

    // CONSTRUCTORS
    public GameState()
    {
        savingAndLoading = new SavingSystem();
        System.out.println("game state initialized");
    }



    // METHODS TO MAKE SOMETHING HAPPEN WHEN THE BUTTONS ARE PRESSED
    public void newGame()
    {

    }

    public void quitGame()
    {

    }

    public boolean saveGame(String path, String name)
    {
        try
        {
            savingAndLoading.save(cityState, path + "\\" + name + ".json");
            System.out.println("Saved");
        }
        catch (IOException e)
        {
            System.out.println("Failed to save");
            return false;
        }

        return true;
    }

    public boolean loadGame(String path)
    {
        try
        {
            //E:\desktop\Per Programmare\NYAHU.json
            cityState = savingAndLoading.load(path);
        }
        catch (IOException e)
        {
            System.out.println("Failed to load");
            e.printStackTrace();
            return false;
        }

        modelState = ModelState.PLAYING;
        System.out.println("Loading");

        return true;
    }

    public void destroyCurrentGame()
    {
        cityState = null;
        modelState = ModelState.NOT_STARTED;
    }



    // TO USE WHEN PLAYER ENTERS IN GAME
    public boolean StartTheGame(String str)
    {
        int widthAndHeight = inputStringToInt(str);
        if(widthAndHeight < 5)
        {
            widthAndHeight = 5;
        }
        else if(widthAndHeight > 20)
        {
            widthAndHeight = 20;
        }

        if(cityState == null)
        {
            cityState = new CityState(widthAndHeight, widthAndHeight);
            modelState = ModelState.PLAYING;

            return true;
        }

        return false;
    }



    // GETTER FOR CITY STATE
    public int getCitySize()
    {
        return cityState.getSizeWidth();
    }

    public Cell[][] getAllCells()
    {
        return cityState.getAllCells();
    }



    // UPDATE
    public void update()
    {

    }



    // PRIVATE METHOD, USED BY: StartTheGame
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
