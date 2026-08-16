package org.example.saving;

import org.example.city.ICity;
import org.example.exceptions.SaveLoadException;

public interface ISaveLoadManager {
    void saveToFile(ICity city, String path) throws SaveLoadException;

    ICity loadFromFile(String path) throws SaveLoadException;
}
