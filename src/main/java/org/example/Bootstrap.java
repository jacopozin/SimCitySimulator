
package org.example;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.stage.Stage;

import javafx.application.Platform;

import java.util.function.Consumer;
import java.util.function.Supplier;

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
        javaFxView.getNewGameButton().setOnAction(e -> inputController.onNewGameClicked(gameState::newGame, javaFxView::setStatePlaying));
        javaFxView.getLoadGameButton().setOnAction(e -> inputController.onLoadGameClicked(gameState::loadGame, javaFxView::setStateStartMenu));
        javaFxView.getQuitGameButton().setOnAction(e -> inputController.onQuitClicked(this::closeApplication, javaFxView::onQuitEvent));

        Consumer<String> consumerStartNewGame = gameState::StartTheGame;
        Supplier<String> supplierStartGame = javaFxView::onStartGameButton;
        javaFxView.getStartGameButton().setOnAction(e -> inputController.onStartGameClicked(consumerStartNewGame, supplierStartGame));
        Runnable action = () -> {};
        javaFxView.getBackGameButton().setOnAction(e -> inputController.onBackGameClicked(action, javaFxView::onBackButton));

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
                gameState.update();
                javaFxView.update();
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
