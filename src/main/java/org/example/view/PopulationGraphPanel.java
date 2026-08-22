package org.example.view;

import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import org.example.ICityObserver;
import org.example.helpers.Snapshot;

public class PopulationGraphPanel implements IGraphPanel, ICityObserver
{
    private final LineChart<Number, Number> chart;
    private XYChart.Series<Number, Number> series;

    public PopulationGraphPanel() {

        NumberAxis xAxis = new NumberAxis();
        NumberAxis yAxis = new NumberAxis();

        xAxis.setLabel("Tick");
        yAxis.setLabel("Population");

        chart = new LineChart<>(xAxis, yAxis);

        chart.setTitle("Population Graph");

        series = new XYChart.Series<>();
        series.setName("Population per Tick");

        chart.getData().add(series);
    }

    @Override
    public LineChart<Number, Number> getChart() {
        return chart;
    }

    @Override
    public void update(Snapshot snapshot)
    {
        series.getData().add(new XYChart.Data<>(snapshot.currentTick(), snapshot.population()));
    }

    @Override
    public void onGameLoaded()
    {
        series.getData().clear();
    }
}
