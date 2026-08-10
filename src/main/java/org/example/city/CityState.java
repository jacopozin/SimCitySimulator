package org.example.city;

import org.example.grid.Cell;
import org.example.grid.Grid;

import java.util.Random;
import java.lang.Math;

public class CityState
{
    private int capital = 0;
    private int population = 0;
    private float happiness = 0;
    private float pollution = 0;

    private Grid grid;

    public CityState(int _sizeWidth, int _sizeHeight)
    {
        System.out.println("CityState initialized");

        Random rand = new Random();
        capital = rand.nextInt(100, 400);
        population = rand.nextInt(20, 60);
        float temp_happiness = rand.nextFloat(50, 100);
        float temp_pollution = rand.nextFloat(5, 40);

        happiness = roundValue(temp_happiness);
        pollution = roundValue(temp_pollution);

        grid = new Grid(_sizeWidth, _sizeHeight);
    }

    public CityState(int _sizeWidth, int _sizeHeight, int _capital, int _population, float _happiness, float _pollution)
    {
        System.out.println("CityState initialized");

        capital = _capital;
        population = _population;

        happiness = roundValue(_happiness);
        pollution = roundValue(_pollution);

        grid = new Grid(_sizeWidth, _sizeHeight);

        //DA COMPLETARE
    }



    // CAPITAL THINGS
    public void modifyCapital(long amount)
    {
        capital += amount;
    }

    public long getCapital()
    {
        return capital;
    }



    // POPULATION THINGS
    public void modifyPopulation(long amount)
    {
        population += amount;
    }

    public long getPopulation()
    {
        return population;
    }



    // HAPPINESS THINGS
    public void modifyHappiness(float amount)
    {
        happiness += roundValue(amount);
        happiness = correctValue(happiness);
    }

    public float getHappiness()
    {
        return happiness;
    }



    // POLLUTION THINGS
    public void ModifyPollution(float amount)
    {
        pollution += roundValue(amount);
        pollution = correctValue(pollution);
    }



    public float getPollution()
    {
        return pollution;
    }



    // GET GRID AND RELATED
    public Grid getGrid()
    {
        return grid;
    }

    public int getSizeWidth()
    {
        return grid.getWidth();
    }

    public int getSizeHeight()
    {
        return grid.getHeight();
    }



    // OTHER UTILITIES
    public Cell[][] getAllCells()
    {
        return grid.getAllCells();
    }

    private float roundValue(float ammount_to_check)
    {
        ammount_to_check = (Math.round(ammount_to_check * 100)) / 100.0f;

        return ammount_to_check;
    }

    private float correctValue(float ammount_to_check)
    {
        if(ammount_to_check < 0)
        {
            ammount_to_check = 0.0f;
        }

        if(ammount_to_check > 100)
        {
            ammount_to_check = 100.0f;
        }

        return ammount_to_check;
    }

    public String toString()
    {
        return "Capital: " + capital + " money" + "\nPopulation: " + population + " people"
        + "\nHappiness: " + happiness + " %" + "\nPollution: " + pollution + " %";
    }
}
