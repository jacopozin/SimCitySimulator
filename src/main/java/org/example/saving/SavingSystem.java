package org.example.saving;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.example.city.CityState;
import org.example.grid.Grid;

import java.io.File;
import java.io.IOException;

public class SavingSystem implements ISavingSystem
{
    private final ObjectMapper mapper = new ObjectMapper();

    public void save(CityState cityState, String path) throws IOException
    {
        //mapper.writeValue(new File(path), cityState);

        ObjectNode root = mapper.createObjectNode();

        root.put("size", cityState.getSizeWidth());
        root.put("capital", cityState.getCapital());
        root.put("population", cityState.getPopulation());
        root.put("happiness", cityState.getHappiness());
        root.put("pollution", cityState.getPollution());

        Grid gridToSave = cityState.getGrid();

        ArrayNode rows = mapper.createArrayNode();

        for(int x = 0; x < cityState.getSizeWidth(); x ++)
        {
            ArrayNode row = mapper.createArrayNode();

            for(int y = 0; y < cityState.getSizeWidth(); y ++)
            {
                ObjectNode cell = mapper.createObjectNode();

                //cell.put("CityElement", gridToSave.getCell(x, y).getElement());
                cell.put("coordX", gridToSave.getCell(x, y).getX());
                cell.put("coordY", gridToSave.getCell(x, y).getY());

                row.add(cell);
            }

            rows.add(row);
        }

        root.set("cells", rows);

        mapper.writeValue(new File(path), root);
    }

    public CityState load(String path) throws IOException
    {
        JsonNode root = mapper.readTree(new File(path));
        int size = root.get("size").asInt();
        int capital = root.get("capital").asInt();
        int population = root.get("population").asInt();
        float happiness = (float) (root.get("happiness").asDouble());
        float pollution = (float) (root.get("pollution").asDouble());

        // CARICA ANCHE LE CASELLE

        return new CityState(size, size, capital, population, happiness, pollution);
    }
}
