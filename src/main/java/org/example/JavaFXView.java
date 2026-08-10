package org.example;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.text.Text;
import javafx.scene.control.TextArea;

import org.example.enums.ViewState;

import java.util.function.Function;

public class JavaFXView
{
    ViewState viewState = ViewState.START_MENU;

    private Stage stage;

    private final Scene menuScene;
    private final Button newGameButton;
    private final Button loadGameButton;
    private final Button quitGameButton;

    private final Scene loadScene;
    private final TextArea loadTextArea;
    private final Button loadButton;
    private final Button loadBackButton;

    private final Scene playingMenuScene;
    private final Button StartGameButton;
    private final Button playingMenubackButton;
    private final TextArea TextBox;

    private final Scene saveMenuScene;
    private final TextArea savePath;
    private final TextArea saveName;
    private final Button saveMenuButton;
    private final Button dontSaveButton;

    private Scene playingScene;
    private Button[][] cellsButtons;
    private final Button playingBackButton;
    private final Button saveBackButton;

    public JavaFXView(Stage _stage)
    {
        // window
        stage = _stage;
        stage.setTitle("Sim City Simulator");



        // MAIN MENU STUFF
        // things that are in the scene
        newGameButton = new Button("New Game");
        loadGameButton = new Button("Load Game");
        quitGameButton = new Button("Quit Game");

        BorderPane menuRoot = new BorderPane();

        VBox layoutMenuMainMenu = new VBox(10);
        layoutMenuMainMenu.setAlignment(Pos.CENTER);
        layoutMenuMainMenu.getChildren().addAll(newGameButton, loadGameButton, quitGameButton);

        menuRoot.setCenter(layoutMenuMainMenu);

        // things drawn on the window
        menuScene = new Scene(menuRoot, 600, 600);
        // END MAIN MENU STUFF



        // PLAYING MENU STUFF
        // things that are in the scene
        StartGameButton = new Button("Start Game");
        playingMenubackButton = new Button("Back");

        BorderPane playingMenuRoot = new BorderPane();

        // Testo
        Label title = new Label("Insert the size of the grid of the city\n(MIN 5, MAX 20, it will be a square)");
        title.setWrapText(true);
        title.setTextAlignment(TextAlignment.CENTER);

        TextBox = new TextArea();
        TextBox.setText("8");
        TextBox.setPromptText("Insert here...");
        TextBox.setEditable(true);
        TextBox.setMaxWidth(200);
        TextBox.setMaxHeight(50);

        VBox layoutMenuPlayingButtons = new VBox(10);
        layoutMenuPlayingButtons.setAlignment(Pos.CENTER);
        layoutMenuPlayingButtons.getChildren().addAll(StartGameButton);

        VBox layoutMenuPlayingButtonsGeneral = new VBox(20);
        layoutMenuPlayingButtonsGeneral.setAlignment(Pos.CENTER);
        layoutMenuPlayingButtonsGeneral.getChildren().addAll(title, TextBox, layoutMenuPlayingButtons);

        playingMenuRoot.setCenter(layoutMenuPlayingButtonsGeneral);
        playingMenuRoot.setBottom(playingMenubackButton);
        playingMenuRoot.setPadding(new Insets(10));

        // things drawn on the window
        playingMenuScene = new Scene(playingMenuRoot, 600, 600);
        // END PLAYING MENU STUFF



        // LOAD MENU STUFF
        BorderPane loadRoot = new BorderPane();

        Label loadText = new Label("Insert file path");
        loadText.setWrapText(true);
        loadText.setTextAlignment(TextAlignment.CENTER);

        loadTextArea = new TextArea("");
        loadTextArea.setPromptText("insert path here...");
        loadTextArea.setEditable(true);
        loadTextArea.setMaxWidth(200);
        loadTextArea.setMaxHeight(50);

        loadButton = new Button("Load");
        loadBackButton = new Button("Back");

        VBox loadVBox = new VBox();
        loadVBox.setAlignment(Pos.CENTER);
        loadVBox.getChildren().addAll(loadText, loadTextArea, loadButton);

        loadRoot.setCenter(loadVBox);
        loadRoot.setBottom(loadBackButton);
        loadRoot.setPadding(new Insets(10));

        loadScene = new Scene(loadRoot, 600, 600);
        // END LOAD MENU STUFF



        // SAVE MENU STUFF
        BorderPane saveMenuRoot = new BorderPane();

        Label saveDescription1 = new Label("Path you want to save the file:");
        savePath = new TextArea("");
        savePath.setPromptText("insert path here...");
        savePath.setEditable(true);
        savePath.setMaxWidth(200);
        savePath.setMaxHeight(50);

        Label saveDescription2 = new Label("Name of the file:");
        saveName = new TextArea("");
        saveName.setPromptText("insert path here...");
        saveName.setEditable(true);
        saveName.setMaxWidth(200);
        saveName.setMaxHeight(50);

        saveMenuButton =  new Button("Save");
        dontSaveButton = new Button("Don't Save");
        saveBackButton = new Button("Back");

        VBox saveVBox = new VBox();
        saveVBox.setAlignment(Pos.CENTER);
        saveVBox.getChildren().addAll(saveDescription1, savePath, saveDescription2, saveName, saveMenuButton, dontSaveButton);

        saveMenuRoot.setCenter(saveVBox);
        saveMenuRoot.setBottom(saveBackButton);

        saveMenuScene = new Scene(saveMenuRoot);
        // END SAVE STUFF



        // PLAYING STUFF
        playingBackButton = new Button("Back");
        // END PLAYING STUFF


        // show
        UpdateScene(menuScene);
    }

    private void UpdateScene(Scene scene)
    {
        double width = stage.getWidth();
        double height = stage.getHeight();

        stage.setScene(scene);
        stage.setWidth(width);
        stage.setHeight(height);
        stage.show();
    }



    // NEW GAME BUTTON AND WHAT IT COMES NEXT
    public Button getNewGameButton()
    {
        return newGameButton;
    }

    public Button getStartGameButton()
    {
        return StartGameButton;
    }

    public String onStartGameButton()
    {
        return TextBox.getText();
    }

    public void createGameContest(int size, CellViewDraw[][] allCellsViewDraw)
    {
        cellsButtons = new Button[size][size];

        GridPane gridOfButtons = new GridPane();
        gridOfButtons.setAlignment(Pos.CENTER);

        for(int x = 0; x < size; x ++)
        {
            for(int y = 0; y < size; y ++)
            {
                cellsButtons[x][y] = new Button();
                cellsButtons[x][y].setMinSize(100, 100);
                cellsButtons[x][y].setPrefSize(100, 100);
                cellsButtons[x][y].setMaxSize(100, 100);

                gridOfButtons.add(cellsButtons[x][y], y, x); // THIS BECAUSE -> FIRST COLUMN SECOND ROW

                Text text = new Text(allCellsViewDraw[x][y].getName());
                text.setWrappingWidth(80);

                cellsButtons[x][y].setGraphic(text);
            }
        }

        ScrollPane playingScrollPane = new ScrollPane();
        playingScrollPane.setContent(gridOfButtons);

        BorderPane playingRoot = new BorderPane();

        playingRoot.setCenter(playingScrollPane);
        playingRoot.setBottom(playingBackButton);
        playingRoot.setPadding(new Insets(10));

        playingScene = new Scene(playingRoot, 600, 600);

        System.out.println(size);
    }

    // LOAD BUTTON AND WHAT IT COMES NEXT
    public Button getLoadGameButton()
    {
        return loadGameButton;
    }

    public Button getLoadButton()
    {
        return loadButton;
    }

    public String getLoadPath()
    {
        return loadTextArea.getText();
    }

    public void onLoadButton()
    {

    }

    // SAVE BUTTON AND WHAT IT COMES NEXT
    public Button getSaveMenuButton()
    {
        return saveMenuButton;
    }

    public String getPathString()
    {
        return savePath.getText();
    }

    public String getNameString()
    {
        return saveName.getText();
    }

    public Button getDontSaveButton()
    {
        return dontSaveButton;
    }

    // QUIT GAME BUTTON AND WHAT IT COMES NEXT
    public Button getQuitGameButton()
    {
        return quitGameButton;
    }

    public void onQuitEvent()
    {

    }

    public Stage onCloseRequest()
    {
        return stage;
    }

    // BACK BUTTONS
    public Button getLoadBackButton()
    {
        return loadBackButton;
    }

    public Button getPlayingMenuBackButton()
    {
        return playingMenubackButton;
    }

    public Button getPlayingBackButton()
    {
        return playingBackButton;
    }

    public Button getSaveBackButton()
    {
        return saveBackButton;
    }

    public void onBackButton()
    {
        if(viewState == ViewState.PLAYING_MENU)
        {
            UpdateScene(menuScene);
            viewState = ViewState.START_MENU;
        }
        else if(viewState == ViewState.LOAD_MENU)
        {
            UpdateScene(menuScene);
            viewState = ViewState.START_MENU;
        }
        else if(viewState == ViewState.PLAYING)
        {
            UpdateScene(saveMenuScene);
            viewState = ViewState.SAVE_MENU;
        }
        else if(viewState == ViewState.SAVE_MENU)
        {
            UpdateScene(playingScene);
            viewState = ViewState.PLAYING;
        }

        // CONTINUA
    }

    // FOR EVERY BUTTON
    public void setViewState(ViewState newViewState)
    {
        viewState = newViewState;
    }



    // things that can be used externally
    public void update()
    {
        if(viewState == ViewState.START_MENU)
        {
            UpdateScene(menuScene);
        }
        else if(viewState == ViewState.LOAD_MENU)
        {
            UpdateScene(loadScene);
        }
        else if(viewState == ViewState.PLAYING_MENU)
        {
            UpdateScene(playingMenuScene);
        }
        else if(viewState == ViewState.PLAYING)
        {
            UpdateScene(playingScene);
        }
        else if(viewState == ViewState.SAVE_MENU)
        {
            UpdateScene(saveMenuScene);
        }
    }
}
