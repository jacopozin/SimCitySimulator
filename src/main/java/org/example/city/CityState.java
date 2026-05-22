package org.example.city;

import org.example.grid.Grid;

import java.util.Random;
import java.lang.Math;

public class CityState
{
    private long capital = 0;
    private long population = 0;
    private float happiness = 0;
    private float pollution = 0;

    private Grid grid;

    public CityState()
    {
        System.out.println("CityState initialized");

        Random rand = new Random();
        capital = rand.nextLong(100, 400);
        population = rand.nextLong(20, 60);
        float temp_happiness = rand.nextFloat(50, 100);
        float temp_pollution = rand.nextFloat(5, 40);

        happiness = roundValue(temp_happiness);
        pollution = roundValue(temp_pollution);

        grid = new Grid(20, 20);
    }

    public CityState(int _capital, int _population, float _happiness, float _pollution)
    {
        System.out.println("CityState initialized");

        capital = _capital;
        population = _population;

        happiness = roundValue(_happiness);
        pollution = roundValue(_pollution);
    }

    // ==============================
    // METODI GETTER
    // (necessari per le regole di emergenza delle Policy e per i test)
    // ==============================

    public long getCapital()
    {
        return capital;
    }

    public long getPopulation()
    {
        return population;
    }

    public float getHappiness()
    {
        return happiness;
    }

    public float getPollution()
    {
        return pollution;
    }

    public void modifyCapital(long amount)
    {
        capital += amount;
    }

    public void modifyPopulation(long amount)
    {
        population += amount;
    }

    public void modifyHappiness(float amount)
    {
        happiness += roundValue(amount);
        happiness = correctValue(happiness);
    }

    public void ModifyPollution(float amount)
    {
        pollution += roundValue(amount);
        pollution = correctValue(pollution);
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

    //BLABLABLA

    public String toString()
    {
        return "Capital: " + capital + " money" + "\nPopulation: " + population + " people"
        + "\nHappiness: " + happiness + " %" + "\nPollution: " + pollution + " %";
    }
}
