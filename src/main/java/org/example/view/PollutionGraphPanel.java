package org.example.view;

import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import org.example.ICityObserver;
import org.example.helpers.Snapshot;

public class PollutionGraphPanel implements IGraphPanel, ICityObserver
{
    private final LineChart<Number, Number> chart;
    private XYChart.Series<Number, Number> series;

    NumberAxis xAxis;
    NumberAxis yAxis;

    public PollutionGraphPanel() {

        xAxis = new NumberAxis();
        yAxis = new NumberAxis();

        xAxis.setLabel("Tick");
        yAxis.setLabel("Pollution");

        xAxis.setAutoRanging(false);

        chart = new LineChart<>(xAxis, yAxis);

        chart.setTitle("Pollution Graph");

        series = new XYChart.Series<>();
        series.setName("Pollution per Tick");

        chart.getData().add(series);
    }

    @Override
    public LineChart<Number, Number> getChart() {
        return chart;
    }

    @Override
    public void update(Snapshot snapshot)
    {
        series.getData().add(new XYChart.Data<>(snapshot.currentTick(), snapshot.pollution()));

        if(!series.getData().isEmpty())
        {
            xAxis.setLowerBound((int)series.getData().getFirst().getXValue());

            xAxis.setUpperBound(snapshot.currentTick());
        }
    }

    @Override
    public void onGameLoaded()
    {
        series.getData().clear();
    }
}
