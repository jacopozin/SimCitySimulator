
package org.example;

import java.util.function.Consumer;
import  java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.BiFunction;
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

    public void onLoadGameClicked(Runnable model, Consumer<ViewState> view)
    {
        model.run();
        view.accept(ViewState.LOAD_MENU);
        System.out.println("Load Game Started");
    }

    public void onLoadClicked(Function<String, Boolean> model, Supplier<String> view, Supplier<Integer> modelGetSize, BiConsumer<Integer, CellViewDraw[][]> viewCreateContest, Consumer<ViewState> viewInCaseOfSuccess, Supplier<Cell[][]> allCellsToPass)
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

    public void onSaveMenuClicked(BiFunction<String, String, Boolean> model, Consumer<ViewState> view, Supplier<String> path, Supplier<String> name)
    {
        if(!path.get().isEmpty() && !name.get().isEmpty())
        {
            if(model.apply(path.get(), name.get()))
            {
                view.accept(ViewState.START_MENU);
                System.out.println("Save menu");
            }
            else
            {
                System.out.println("Failed");
            }
        }
    }

    public void onDontSaveClicked(Runnable model, Consumer<ViewState> view)
    {
        model.run();
        view.accept(ViewState.START_MENU);
    }

    public void onSaveBackClicked(Runnable model, Runnable view)
    {
        model.run();
        view.run();
        System.out.println("Back at previous state");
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

    public void onBackGameClicked(Supplier<Boolean> model, Runnable view)
    {
        if(model.get())
        {
            view.run();
            System.out.println("Back at previous state");
        }
        else
        {
            System.out.println("Failed");
        }
    }
}
