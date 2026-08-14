package org.example.saving;

import org.example.city.City;

import java.io.IOException;

public interface ISavingSystem {

    void save(City city, String path) throws IOException;

    City load(String path) throws IOException;
}