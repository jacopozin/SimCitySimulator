package org.example.view;

import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import org.example.ICityObserver;
import org.example.helpers.Snapshot;

public class BudgetGraphPanel implements IGraphPanel, ICityObserver
{
    private final LineChart<Number, Number> chart;
    private XYChart.Series<Number, Number> series;

    public BudgetGraphPanel() {

        NumberAxis xAxis = new NumberAxis();
        NumberAxis yAxis = new NumberAxis();

        xAxis.setLabel("Tick");
        yAxis.setLabel("Budget");

        chart = new LineChart<>(xAxis, yAxis);

        chart.setTitle("Budget Graph");

        series = new XYChart.Series<>();
        series.setName("Budget per Tick");

        chart.getData().add(series);
    }

    @Override
    public LineChart<Number, Number> getChart() {
        return chart;
    }

    @Override
    public void update(Snapshot snapshot)
    {
        series.getData().add(new XYChart.Data<>(snapshot.currentTick(), snapshot.budget()));
    }

    @Override
    public void onGameLoaded()
    {
        series.getData().clear();
    }
}
