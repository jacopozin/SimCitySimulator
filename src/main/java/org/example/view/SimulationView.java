package org.example.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.example.ICityObserver;
import org.example.controller.IController;
import javafx.scene.Parent;

import javafx.scene.layout.BorderPane;

import javafx.event.ActionEvent;
import org.example.enums.ElementType;
import org.example.enums.PolicyType;
import org.example.exceptions.GameActionException;
import org.example.helpers.CellData;
import org.example.helpers.Snapshot;

import java.io.File;
import java.util.List;


public class SimulationView implements ICityObserver
{
    private final SceneNavigator navigator;
    private final IController controller;

    // FOR LEFT PART
    private final TextField xTextField;
    private final TextField yTextField;

    private final Stage graphWindow;
    private final BudgetGraphPanel budgetionGraphPanel;
    private final PopulationGraphPanel populationGraphPanel;
    private final PollutionGraphPanel pollutionGraphPanel;
    private final HappinessGraphPanel happinessGraphPanel;
    private final VBox graphButtonsVBox;
    private HBox graphHBox;

    private final ComboBox<ElementType> elementTypeCellSelector;
    private final ComboBox<PolicyType> elementTypePolicySelector;

    // FOR CENTRAL PART
    private final int gridWidth;
    private final int gridHeight;
    private GridPane sliderGridBox;

    // FOR RIGHT PART
    private final Label budgetLabel;
    private final Label populationLabel;
    private final Label pollutionLabel;
    private final Label happinessLabel;
    private final Label tickLabel;

    private final FileChooser loadFileChooser;
    private final FileChooser saveFileChooser;



    private final BorderPane root;



    public SimulationView(SceneNavigator navigator, IController controller, int gridWidth, int gridHeight, BudgetGraphPanel budgetionGraphPanel, PopulationGraphPanel populationGraphPanel, PollutionGraphPanel pollutionGraphPanel, HappinessGraphPanel happinessGraphPanel)
    {
        this.navigator = navigator;
        this.controller = controller;
        this.gridWidth = gridWidth;
        this.gridHeight = gridHeight;

        this.budgetionGraphPanel = budgetionGraphPanel;
        this.populationGraphPanel = populationGraphPanel;
        this.pollutionGraphPanel = pollutionGraphPanel;
        this.happinessGraphPanel = happinessGraphPanel;

        // LEFT PANEL
        Label leftLabel = new Label("PLACEMENT");

        Label xLabel = new Label("X coords: ");
        xTextField = new TextField();
        HBox xCoordsHBox = new HBox(xLabel, xTextField);
        xCoordsHBox.setPadding(new Insets(5));

        Label yLabel = new Label("Y coords: ");
        yTextField = new TextField();
        HBox yCoordsHBox = new HBox(yLabel, yTextField);
        yCoordsHBox.setPadding(new Insets(5));

        elementTypeCellSelector = new ComboBox<>();
        elementTypeCellSelector.getItems().addAll(ElementType.values());

        Button applyCellButton = new Button("Apply Changes");

        VBox leftTopVBox = new VBox(3, leftLabel, xCoordsHBox, yCoordsHBox, elementTypeCellSelector, applyCellButton);
        leftTopVBox.setAlignment(Pos.CENTER);



        Label policyLabel = new Label("POLICY");
        elementTypePolicySelector = new ComboBox<>();
        elementTypePolicySelector.getItems().addAll(PolicyType.values());

        Button applyPolicyButton = new Button("Apply Changes");

        VBox leftCenterVBox = new VBox(3, policyLabel, elementTypePolicySelector, applyPolicyButton);
        leftCenterVBox.setAlignment(Pos.CENTER);



        Button showHideGraphButton = new Button("SHOW / HIDE GRAPH");
        VBox leftBottomVBox = new VBox(5, showHideGraphButton);

        Button budgetGraphButton = new Button("Show Budget");
        Button populationGraphButton = new Button("Show Population");
        Button pollutionGraphButton = new Button("Show Pollution");
        Button happinessGraphButton = new Button("Show Happiness");

        graphButtonsVBox = new VBox(5, budgetGraphButton, populationGraphButton, pollutionGraphButton, happinessGraphButton);
        graphHBox = new HBox(5, graphButtonsVBox, budgetionGraphPanel.getChart());
        Scene graphScene = new Scene(graphHBox, 400, 400);
        graphWindow = new Stage();
        graphWindow.setScene(graphScene);
        graphWindow.setTitle("City Metrics");
        // END LEFT PANEL



        //CENTRAL PANEL
        sliderGridBox = new GridPane();
        sliderGridBox.setHgap(1);
        sliderGridBox.setVgap(1);

        for(int x = 0; x < gridWidth; x ++)
        {
            for(int y = 0; y < gridHeight; y ++)
            {
                Button ceelButton = new Button();
                setDefaultButtons(ceelButton, sliderGridBox, x, y);
            }
        }

        ScrollPane slider = new ScrollPane(sliderGridBox);
        // END CENTRAL PANEL



        // RIGHT PANEL
        Label budgetLabelDescription = new Label("Budget:");
        Label populationLabelDescription = new Label("Population:");
        Label pollutionLabelDescription = new Label("Pollution:");
        Label happinessLabelDescription = new Label("Happiness:");
        Label tickLabelDescription = new Label("Tick:");

        budgetLabel = new Label("0");
        populationLabel = new Label("0");
        pollutionLabel = new Label("0");
        happinessLabel = new Label("0");
        tickLabel = new Label("0");

        HBox budgetHBox = new HBox(budgetLabelDescription, budgetLabel);
        HBox populationHBox = new HBox(populationLabelDescription, populationLabel);
        HBox pollutionHBox = new HBox(pollutionLabelDescription, pollutionLabel);
        HBox happinessHBox = new HBox(happinessLabelDescription, happinessLabel);
        HBox tickHBox = new HBox(tickLabelDescription, tickLabel);

        VBox rightTopVBox = new VBox(5, budgetHBox, populationHBox, pollutionHBox, happinessHBox, tickHBox);
        rightTopVBox.setAlignment(Pos.CENTER);

        Label rightCenterLabel = new Label("UTILITY");

        Button advanceTickGameButton = new Button("Advance Tick");

        VBox rightCenterVBox = new VBox(5, rightCenterLabel, advanceTickGameButton);
        rightCenterVBox.setAlignment(Pos.CENTER);



        Label rightBottomLabel = new Label("SAVE AND LOAD");

        Button saveGameButton = new Button("Save");
        Button loadGameButton = new Button("Load");

        loadFileChooser = new FileChooser();
        loadFileChooser.setTitle("Choose a file to load:");

        saveFileChooser = new FileChooser();
        saveFileChooser.setTitle("Choose where to save the game:");

        VBox rightBottomVBox = new VBox(5, rightBottomLabel, saveGameButton, loadGameButton);
        rightBottomVBox.setAlignment(Pos.BOTTOM_CENTER);
        // END RIGHT PANEL



        BorderPane leftPane = new BorderPane();
        leftPane.setPadding(new Insets(10));
        leftPane.setTop(leftTopVBox);
        leftPane.setCenter(leftCenterVBox);
        leftPane.setBottom(leftBottomVBox);

        BorderPane centerPane = new BorderPane();
        centerPane.setCenter(slider);
        centerPane.setPadding(new Insets(10));

        BorderPane rightPane = new BorderPane();
        rightPane.setPadding(new Insets(10));
        rightPane.setTop(rightTopVBox);
        rightPane.setCenter(rightCenterVBox);
        rightPane.setBottom(rightBottomVBox);



        // SET EVERYTHING
        root = new BorderPane();
        root.setLeft(leftPane);
        root.setCenter(centerPane);
        root.setRight(rightPane);



        // LEFT BUTTONS
        applyCellButton.setOnAction(e -> onApplyCellGameButtonClicked());
        applyPolicyButton.setOnAction(e -> onApplyPolicyGameButtonClicked());
        showHideGraphButton.setOnAction(e -> onShowHideButtonClicked());

        // CENTRAL BUTTONS
        // in the loop

        // RIGHT BUTTONS
        advanceTickGameButton.setOnAction(e -> onAdvanceTickGameButtonClicked());
        loadGameButton.setOnAction(e -> onLoadGameButtonClicked());
        saveGameButton.setOnAction(e  -> onSaveGameButtonClicked());



        // ADDITIONAL WINDOW
        budgetGraphButton.setOnAction(e -> onShowBudgetButtonClicked());
        populationGraphButton.setOnAction(e -> onShowPopulationButtonClicked());
        pollutionGraphButton.setOnAction(e -> onShowPollutionButtonClicked());
        happinessGraphButton.setOnAction(e -> onShowHappinessButtonClicked());
    }

    public Parent getRoot()
    {
        return root;
    }



    // UPDATE
    @Override
    public void update(Snapshot snapshot)
    {
        budgetLabel.setText(String.valueOf(snapshot.budget()));
        populationLabel.setText(String.valueOf(snapshot.population()));
        pollutionLabel.setText(String.valueOf(snapshot.pollution()));
        happinessLabel.setText(String.valueOf(snapshot.happiness()));
        tickLabel.setText(String.valueOf(snapshot.currentTick()));

        elementTypePolicySelector.setValue(snapshot.activePolicyType());
    }



    // GRID CELL VIEW BEHAVIOUR
    public void onGenericGridElementClicked(ActionEvent event)
    {
        Button button = (Button)event.getSource();
        int[] coordinates = (int[]) button.getUserData();

        int x = coordinates[0];
        int y = coordinates[1];

        xTextField.setText(String.valueOf(x));
        yTextField.setText(String.valueOf(y));
    }

    public void onApplyPolicyGameButtonClicked()
    {
        controller.switchPolicyTo(elementTypePolicySelector.getValue());
    }

    public  void onApplyCellGameButtonClicked()
    {
        try
        {
            controller.placeElement(Integer.parseInt(xTextField.getText()), Integer.parseInt(yTextField.getText()), elementTypeCellSelector.getValue());

            sliderGridBox.getChildren();

            for (Node node : sliderGridBox.getChildren())
            {

                Integer column = GridPane.getColumnIndex(node);
                Integer row = GridPane.getRowIndex(node);

                if (column != null && row != null &&
                        column == Integer.parseInt(xTextField.getText()) && row == Integer.parseInt(yTextField.getText()))
                {
                    Button nodeButton = (Button)node;

                    nodeButton.setText(elementTypeCellSelector.getValue().getName());
                    nodeButton.setStyle(chooseButtonColor(elementTypeCellSelector.getValue()));
                }
            }
        }
        catch (GameActionException e)
        {
            System.out.println(e.getMessage());
        }
    }

    // GRAPH PART
    public void onShowHideButtonClicked()
    {
        if (graphWindow.isShowing())
        {
            graphWindow.hide();
        } else
        {
            graphWindow.show();
        }
    }

    public void onShowBudgetButtonClicked()
    {
        graphHBox.getChildren().clear();
        graphHBox.getChildren().addAll(graphButtonsVBox, budgetionGraphPanel.getChart());
    }

    public void onShowPopulationButtonClicked()
    {
        graphHBox.getChildren().clear();
        graphHBox.getChildren().addAll(graphButtonsVBox, populationGraphPanel.getChart());
    }
    public void onShowPollutionButtonClicked()
    {
        graphHBox.getChildren().clear();
        graphHBox.getChildren().addAll(graphButtonsVBox, pollutionGraphPanel.getChart());
    }
    public void onShowHappinessButtonClicked()
    {
        graphHBox.getChildren().clear();
        graphHBox.getChildren().addAll(graphButtonsVBox, happinessGraphPanel.getChart());
    }



    // SIMULATION ENGINE
    public void onAdvanceTickGameButtonClicked()
    {
        controller.advanceTick();
    }



    // SAVE AND LOAD
    public void onLoadGameButtonClicked()
    {
        File selectedFile = loadFileChooser.showOpenDialog(null);
        String path = "";

        if (selectedFile != null)
        {
            path = selectedFile.getAbsolutePath();

            System.out.println(path);

            List<CellData> returnedElements = null;

            try
            {
                returnedElements = controller.loadGame(path);
            }
            catch (GameActionException e)
            {
                System.out.println(e.getMessage());
            }

            updateGridViewOnLoad(returnedElements);
        }
    }

    public void updateGridViewOnLoad(List<CellData> cells)
    {
        sliderGridBox.getChildren().clear();

        for(CellData cell : cells)
        {
            System.out.println(cell.type().getName());
            System.out.println(cell.type());

            Button cellButton = new Button();

            cellButton.setUserData(new int[]{cell.x(), cell.y()});
            setGridButtonStyle(cellButton,
                    cell.type().getName(),
                    Pos.CENTER,
                    chooseButtonColor(cell.type()),
                    100,
                    100,
                    true,
                    TextAlignment.CENTER
                    );

            System.out.println(cellButton);
            System.out.println(chooseButtonColor(cell.type()));

            sliderGridBox.add(cellButton, cell.x(), cell.y());
        }

        for(int x = 0; x < gridWidth; x ++)
        {
            for(int y = 0; y < gridHeight; y ++)
            {
                Button cellButton = (Button)getNodeAt(sliderGridBox, x, y);

                if(cellButton == null)
                {
                    cellButton =  new Button();
                    setDefaultButtons(cellButton, sliderGridBox, x, y);
                }
            }
        }
    }

    private Node getNodeAt(GridPane gridPane, int x, int y) {
        for (Node node : gridPane.getChildren()) {

            Integer column = GridPane.getColumnIndex(node);
            Integer row = GridPane.getRowIndex(node);

            if (column != null && row != null &&
                    column == x && row == y) {
                return node;
            }
        }

        return null;
    }

    private void setDefaultButtons(Button button, GridPane gridPane, int x, int y)
    {
        setGridButtonStyle(button,
                "EMPTY",
                Pos.CENTER,
                        """
                        -fx-background-color: #F5F5F5;
                        -fx-padding: 10px;
                        """,
                100,
                100,
                true,
                TextAlignment.CENTER
                );

        button.setUserData(new int[]{x, y});
        button.setOnAction(e -> onGenericGridElementClicked(e));

        gridPane.add(button, x, y);
    }

    private String chooseButtonColor(ElementType elementType)
    {
        if(elementType == ElementType.RESIDENTIAL)
        {
            return """
                    -fx-background-color: #E57373;
                    """;
        }
        else if(elementType == ElementType.INDUSTRIAL)
        {
            return """
                    -fx-background-color: #64B5F6;
                    """;
        }
        else if(elementType == ElementType.COMMERCIAL)
        {
            return """
                    -fx-background-color: #FFB74D;
                    """;
        }
        else if(elementType == ElementType.PARK)
        {
            return """
                    -fx-background-color: #81C784;
                    """;
        }
        else if(elementType == ElementType.ROAD)
        {
            return """
                    -fx-background-color: #9E9E9E;
                    """;
        }
        else if(elementType == ElementType.POWER_PLANT)
        {
            return """
                    -fx-background-color: #FFD54F;
                    """;
        }
        else
        {
            return """
                    -fx-background-color: #F5F5F5;
                    """;
        }
    }

    private void setGridButtonStyle(Button button, String name, Pos pos, String style, int xPrefSize, int yPrefSize, boolean wrapped, TextAlignment textAligment)
    {
        button.setText(name);
        button.setAlignment(pos);
        button.setStyle(style);
        button.setPrefSize(xPrefSize, yPrefSize);
        button.setWrapText(wrapped);
        button.setTextAlignment(textAligment);
    }

    public void onSaveGameButtonClicked()
    {
        saveFileChooser.setInitialFileName("save.json");
        File file = saveFileChooser.showSaveDialog(null);

        if(file == null)
        {
            return;
        }

        String path = file.getAbsolutePath();
        System.out.println(path);

        try
        {
            controller.saveGame(path);
        }
        catch (GameActionException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
