package org.example.model.saving;

import org.example.model.city.ICity;
import org.example.exceptions.SaveLoadException;

public interface ISaveLoadManager {
    void saveToFile(ICity city, String path) throws SaveLoadException;

    ICity loadFromFile(String path) throws SaveLoadException;
}
