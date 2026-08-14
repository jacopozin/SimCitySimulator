package org.example;

import org.example.city.CityState;
import org.example.enums.ModelState;
import org.example.grid.Cell;
import org.example.saving.SavingSystem;
import org.example.city.City;
import org.example.city.CityState;
import org.example.grid.Grid;

import java.io.IOException;

public class GameState {

    private static ModelState modelState = ModelState.NOT_STARTED;
    private static City city;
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
            savingAndLoading.save(
                    city,
                    path + "\\" + name + ".json"
            );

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
            city = savingAndLoading.load(path);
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
        city = null;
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

        if(city == null)
        {
            CityState cityState = new CityState(
                    250,    // budget iniziale
                    40,     // popolazione iniziale
                    15.0f,  // inquinamento iniziale
                    70.0f,  // felicità iniziale
                    0       // tick iniziale
            );

            Grid grid = new Grid(widthAndHeight, widthAndHeight);

            city = new City(cityState, grid);
            modelState = ModelState.PLAYING;

            return true;
        }

        return false;
    }



    // GETTER FOR CITY STATE
    public int getCitySize()
    {
        return city.getGrid().getWidth();
    }

    public Cell[][] getAllCells()
    {
        Grid grid = city.getGrid();

        Cell[][] cells =
                new Cell[grid.getWidth()][grid.getHeight()];

        for (Cell cell : grid.getAllCells())
        {
            cells[cell.getX()][cell.getY()] = cell;
        }

        return cells;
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
