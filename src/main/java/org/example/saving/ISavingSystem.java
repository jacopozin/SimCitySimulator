package org.example.saving;

import org.example.city.CityState;

import java.io.IOException;

public interface ISavingSystem
{
    public void save(CityState cityState, String path)throws IOException;
    public CityState load(String path) throws IOException;
}
