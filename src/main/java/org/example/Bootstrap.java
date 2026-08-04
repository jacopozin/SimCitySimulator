
package org.example;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.stage.Stage;

import javafx.application.Platform;

import org.example.enums.ModelState;
import org.example.enums.ViewState;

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
        javaFxView.getNewGameButton().setOnAction(e -> inputController.onNewGameClicked(gameState::newGame, javaFxView::setViewState));
        javaFxView.getLoadGameButton().setOnAction(e -> inputController.onLoadGameClicked(gameState::loadGame, javaFxView::setStateStartMenu));
        javaFxView.getQuitGameButton().setOnAction(e -> inputController.onQuitClicked(this::closeApplication, javaFxView::onQuitEvent));

        javaFxView.getStartGameButton().setOnAction(e -> inputController.onStartGameClicked(gameState::StartTheGame, javaFxView::onStartGameButton, gameState::getCitySize, javaFxView::createGameContest, javaFxView::setViewState, gameState::getAllCells));
        javaFxView.getBackGameButton().setOnAction(e -> inputController.onBackGameClicked(() -> {}, javaFxView::onBackButton));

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
