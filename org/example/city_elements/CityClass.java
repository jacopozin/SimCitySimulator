package city_elements;

import java.util.Random;
import grid_and_cell.Grid;

public class CityClass
{
    private long capital = 0;
    private long population = 0;
    private float happiness = 0;
    private float pollution = 0;

    private final Grid city_grid;

    public CityClass()
    {
        Random rand = new Random();
        capital = rand.nextLong(100, 400);
        population = rand.nextLong(20, 60);
        float temp_happiness = rand.nextFloat(50, 100);
        float temp_pollution = rand.nextFloat(5, 40);

        happiness = ((int)(temp_happiness * 10)) / 10.0f;
        pollution = ((int)(temp_pollution * 10)) / 10.0f;

        city_grid = new Grid(0, 0);
    }

    public void ModifyCapital(long amount)
    {
        capital += amount;
    }

    public void ModifyPopulation(long amount)
    {
        population += amount;
    }

    public void ModifyHappiness(float amount)
    {
        happiness += ((int)(amount * 100)) / 100.0f;

        if(happiness < 0)
        {
            happiness = 0;
        }
        if(happiness > 100)
        {
            happiness = 100;
        }
    }

    public void ModifyPollution(float amount)
    {
        pollution += ((int)(amount * 100)) / 100.0f;

        if(pollution < 0)
        {
            pollution = 0;
        }
        if(pollution > 100)
        {
            pollution = 100;
        }
    }

    public String toString()
    {
        return "Capital: " + capital + " money" + "\nPopulation: " + population + " people"
        + "\nHappiness: " + happiness + " %" + "\nPollution: " + pollution + " %";
    }
}
