package org.example.model.saving;

import org.example.model.city.City;

import java.io.IOException;

public interface ISavingSystem {

    void save(City city, String path) throws IOException;

    City load(String path) throws IOException;
}