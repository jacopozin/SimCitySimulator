
package org.example;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.stage.Stage;

import javafx.application.Platform;

public class Bootstrap extends Application
{
    GameState gameState;
    JavaFXView javaFxView;
    InputController inputController;
    AnimationTimer gameLoop;

    @Override
    public void start(Stage stage)
    {
        // model
        gameState = new GameState();
        // view
        javaFxView = new JavaFXView(stage);
        //controller
        inputController = new InputController();



        // Start of the game and initialization of standard correlations
        // TO NEW GAME
        javaFxView.getNewGameButton().setOnAction(e -> inputController.onNewGameClicked(gameState::newGame, javaFxView::setViewState));
        // TO LOAD
        javaFxView.getLoadGameButton().setOnAction(e -> inputController.onLoadGameClicked(() -> {}, javaFxView::setViewState));
        javaFxView.getLoadButton().setOnAction(e -> inputController.onLoadClicked(gameState::loadGame, javaFxView::getLoadPath, gameState::getCitySize, javaFxView::createGameContest, javaFxView::setViewState, gameState::getAllCells));
        // TO SAVE
        javaFxView.getSaveMenuButton().setOnAction(e -> inputController.onSaveMenuClicked(gameState::saveGame, javaFxView::setViewState, javaFxView::getPathString, javaFxView::getNameString));
        javaFxView.getDontSaveButton().setOnAction(e -> inputController.onDontSaveClicked(gameState::destroyCurrentGame, javaFxView::setViewState));
        // TO QUIT
        javaFxView.getQuitGameButton().setOnAction(e -> inputController.onQuitClicked(this::closeApplication, javaFxView::onQuitEvent));
        // TO ACTUALLY START
        javaFxView.getStartGameButton().setOnAction(e -> inputController.onStartGameClicked(gameState::StartTheGame, javaFxView::onStartGameButton, gameState::getCitySize, javaFxView::createGameContest, javaFxView::setViewState, gameState::getAllCells));
        // BACK BUTTON THINGS
        javaFxView.getLoadBackButton().setOnAction(e -> inputController.onBackGameClicked(() -> { return true; }, javaFxView::onBackButton));
        javaFxView.getPlayingMenuBackButton().setOnAction(e -> inputController.onBackGameClicked(() -> { return true; }, javaFxView::onBackButton));
        javaFxView.getPlayingBackButton().setOnAction(e -> inputController.onBackGameClicked(() -> {return true; }, javaFxView::onBackButton));
        javaFxView.getSaveBackButton().setOnAction(e ->  inputController.onBackGameClicked(() -> {return true; }, javaFxView::onBackButton));

        // for when it will have to close
        javaFxView.onCloseRequest().setOnCloseRequest(e -> {
            closeApplication();
        });

        // main loop
        gameLoop = new AnimationTimer()
        {
            @Override
            public void handle(long now)
            {
                //inputController.update(gameState::getModelState, javaFxView::setViewState);
                javaFxView.update();
                gameState.update();
            }
        };

        gameLoop.start();
    }

    private void closeApplication()
    {
        gameLoop.stop();
        Platform.exit();
    }
}
