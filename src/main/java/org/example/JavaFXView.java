package org.example;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

import org.example.enums.ViewState;

public class JavaFXView
{
    ViewState viewState = ViewState.START_MENU;

    private Stage stage;

    private final Scene menuScene;
    private final Button newGameButton;
    private final Button loadGameButton;
    private final Button quitGameButton;

    private final Scene playingMenuScene;
    private final Button StartGameButton;
    private final Button backGameButton;
    private final TextArea TextBox;

    private Scene playingScene;
    private Button[][] cellsButtons;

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
        backGameButton = new Button("Back");

        BorderPane playingMenuRoot = new BorderPane();

        // Testo
        Label title = new Label("Insert the size of the grid of the city\n(MAX 20, it will be a square)");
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
        layoutMenuPlayingButtons.getChildren().addAll(StartGameButton, backGameButton);

        VBox layoutMenuPlayingButtonsGeneral = new VBox(20);
        layoutMenuPlayingButtonsGeneral.setAlignment(Pos.CENTER);
        layoutMenuPlayingButtonsGeneral.getChildren().addAll(title, TextBox, layoutMenuPlayingButtons);

        playingMenuRoot.setCenter(layoutMenuPlayingButtonsGeneral);

        // things drawn on the window
        playingMenuScene = new Scene(playingMenuRoot, 600, 600);
        // END PLAYING MENU STUFF



        // show
        UpdateScene(menuScene);
    }

    private void UpdateScene(Scene scene)
    {
        stage.setScene(scene);
        stage.show();
    }



    // active changes to the state
    public Button getNewGameButton()
    {
        return newGameButton;
    }

    public Button getLoadGameButton()
    {
        return loadGameButton;
    }

    public void setStateStartMenu()
    {
        // DA FARE
    }

    public Button getQuitGameButton()
    {
        return quitGameButton;
    }

    public void onQuitEvent()
    {

    }

    public Button getStartGameButton()
    {
        return StartGameButton;
    }

    public String onStartGameButton()
    {
        return TextBox.getText();
    }

    public Button getBackGameButton()
    {
        return backGameButton;
    }

    public void onBackButton()
    {
        if(viewState == ViewState.PLAYING_MENU)
        {
            UpdateScene(menuScene);
            viewState = ViewState.START_MENU;
        }

        // CONTINUA
    }



    public void createGameContest(int size, CellViewDraw[][] allCellsViewDraw)
    {
        cellsButtons = new Button[size][size];



        BorderPane playingRoot = new BorderPane();

        VBox spacingBetweenButtons = new VBox(10);
        spacingBetweenButtons.setAlignment(Pos.CENTER);

        for(int x = 0; x < size; x ++)
        {
            for(int y = 0; y < size; y ++)
            {
                cellsButtons[x][y] = new Button(allCellsViewDraw[x][y].getName());
                spacingBetweenButtons.getChildren().add(cellsButtons[x][y]);
            }
        }

        playingRoot.setCenter(spacingBetweenButtons);

        playingScene = new Scene(playingRoot, 600, 600);

        System.out.println(size);
    }

    // passive changes to the state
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
        else if(viewState == ViewState.PLAYING_MENU)
        {
            UpdateScene(playingMenuScene);
        }
        else if(viewState == ViewState.PLAYING)
        {
            UpdateScene(playingScene);
        }
    }

    public Stage onCloseRequest()
    {
        return stage;
    }
}
