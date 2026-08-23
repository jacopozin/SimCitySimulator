
package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.application.Application;
import javafx.stage.Stage;

import org.example.model.city.City;
import org.example.model.city.CityState;
import org.example.controller.Controller;
import org.example.controller.IController;
import org.example.model.grid.Grid;
import org.example.model.grid.element.ElementFactory;
import org.example.model.saving.SaveLoadManager;
import org.example.model.simulationEngine.SimulationEngine;
import org.example.view.*;

public class Bootstrap extends Application
{
    @Override
    public void start(Stage stage)
    {
        // MODEL
        CityState cityState = new CityState(1000, 20, 0, 0, 0);
        Grid grid = new Grid();
        City city = new City(cityState, grid);

        ElementFactory elementFactory = new ElementFactory();
        ObjectMapper mapper = new ObjectMapper();
        SaveLoadManager saveLoadManager = new SaveLoadManager(elementFactory, mapper);

        SimulationEngine engine = new SimulationEngine(city, saveLoadManager, elementFactory);

        // CONTROLLER
        IController controller = new Controller(engine);

        // VIEW
        SceneNavigator navigator = new SceneNavigator(stage);

        BudgetGraphPanel budgetGraph = new BudgetGraphPanel();
        PopulationGraphPanel populationGraph = new PopulationGraphPanel();
        PollutionGraphPanel pollutionGraph = new PollutionGraphPanel();
        HappinessGraphPanel happinessGraph = new HappinessGraphPanel();

        SimulationView simulationView = new SimulationView(navigator, controller, 20, 20, budgetGraph, populationGraph, pollutionGraph, happinessGraph); // DA CAMBIARE I VALORI DIRETTI!!!
        MenuView menuView = new MenuView(navigator, controller, simulationView);

        navigator.setScenes(menuView.getRoot(), simulationView.getRoot());

        // REGISTRAZIONE COME OBSERVER
        controller.registerObserver(budgetGraph);
        controller.registerObserver(populationGraph);
        controller.registerObserver(pollutionGraph);
        controller.registerObserver(happinessGraph);

        controller.registerObserver(simulationView);

        // INIZIALIZZO IL MODEL
        controller.initialize();

        // MOSTRO IL MENU
        navigator.showMenu();

        stage.setTitle("Sim City Simulator");
        stage.show();
    }
}
