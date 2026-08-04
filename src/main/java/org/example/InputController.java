
package org.example;

import java.util.function.Consumer;
import  java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;

import org.example.grid.Cell;
import org.example.enums.ModelState;
import org.example.enums.ViewState;

public class InputController
{
    public InputController()
    {
        System.out.println("InputController initialized");
    }



    public void onNewGameClicked(Runnable model, Consumer<ViewState> view)
    {
        model.run();
        view.accept(ViewState.PLAYING_MENU);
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

    public void onStartGameClicked(Function<String, Boolean> model, Supplier<String> view, Supplier<Integer> modelGetSize, BiConsumer<Integer, CellViewDraw[][]> viewCreateContest, Consumer<ViewState> viewInCaseOfSuccess, Supplier<Cell[][]> allCellsToPass)
    {
        if(model.apply(view.get()))
        {
            int size = modelGetSize.get();
            Cell[][] cells = allCellsToPass.get();
            CellViewDraw[][] obj = new CellViewDraw[size][size];
            for(int x = 0; x < size; x ++)
            {
                for(int y = 0; y < size; y ++)
                {
                    //obj[x][y] = new CellViewDraw(cells[x][y].);
                    obj[x][y] = new CellViewDraw("CAZZO PALLE E SUDORE");
                }
            }

            viewCreateContest.accept(size, obj);
            viewInCaseOfSuccess.accept(ViewState.PLAYING);
        }
    }

    public void onBackGameClicked(Runnable model, Runnable view)
    {
        model.run();
        view.run();
        System.out.println("Back at previous state");
    }



    /*public void update(Supplier<ModelState> currentModelState, Consumer<ViewState> currentViewState)
    {
        /*if(currentModelState.get() == ModelState.PLAYING)
        {
            // AAA
        }* /
    }*/
}
