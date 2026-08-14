package org.example.saving;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.example.city.City;
import org.example.city.CityState;
import org.example.grid.Grid;

import java.io.File;
import java.io.IOException;

public class SavingSystem implements ISavingSystem {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public void save(City city, String path) throws IOException {

        CityState cityState = city.getCityState();
        Grid grid = city.getGrid();

        ObjectNode root = mapper.createObjectNode();

        root.put("width", grid.getWidth());
        root.put("height", grid.getHeight());

        root.put("budget", cityState.getBudget());
        root.put("population", cityState.getPopulation());
        root.put("happiness", cityState.getHappiness());
        root.put("pollution", cityState.getPollution());
        root.put("currentTick", cityState.getCurrentTick());

        mapper.writeValue(new File(path), root);
    }

    @Override
    public City load(String path) throws IOException {

        JsonNode root = mapper.readTree(new File(path));

        int width = root.get("width").asInt();
        int height = root.get("height").asInt();

        int budget = root.get("budget").asInt();
        int population = root.get("population").asInt();
        float happiness = (float) root.get("happiness").asDouble();
        float pollution = (float) root.get("pollution").asDouble();
        int currentTick = root.get("currentTick").asInt();

        CityState cityState = new CityState(
                budget,
                population,
                pollution,
                happiness,
                currentTick
        );

        Grid grid = new Grid(width, height);

        return new City(cityState, grid);
    }
}