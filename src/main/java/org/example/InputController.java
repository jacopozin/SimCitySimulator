
package org.example;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class InputController
{
    public InputController()
    {
        System.out.println("InputController initialized");
    }



    public void onNewGameClicked(Runnable model, Runnable view)
    {
        model.run();
        view.run();
        System.out.println("New Game Started");
    }

    public void onLoadGameClicked(Runnable model, Runnable view)
    {
        model.run();
        view.run();
        System.out.println("Load Game Started");
    }

    public void onQuitClicked(Runnable model, Runnable view)
    {
        model.run();
        view.run();
        System.out.println("Quit Game");
    }

    public void onStartGameClicked(Consumer<String> model, Supplier<String> view)
    {
        model.accept(view.get());
        System.out.println("Game started");
    }

    public void onBackGameClicked(Runnable model, Runnable view)
    {
        model.run();
        view.run();
        System.out.println("Back at previous state");
    }
}
