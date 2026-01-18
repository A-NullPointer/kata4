package appllication.view;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Desktop extends JFrame {
    private Desktop() {
        this.setTitle("Movie Histogram");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800, 600);
        this.setLocationRelativeTo(null);
    }

    public static Desktop create() {
        return new Desktop();
    }

    public Desktop display(HistogramMap histogram) {
        this.getContentPane().add(chartPanelWith(histogram));
        this.setVisible(true);
        return this;
    }

    private ChartPanel chartPanelWith(HistogramMap histogram) {
        return new ChartPanel(chartWith(histogram));
    }

    private JFreeChart chartWith(HistogramMap histogram) {
        return ChartFactory.createBarChart(
                histogram.title(),
                histogram.x(),
                histogram.y(),
                datasetWith(histogram),
                PlotOrientation.VERTICAL,
                true,
                true,
                false
        );
    }

    private CategoryDataset datasetWith(HistogramMap histogram) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        // Convertir a lista y ordenar
        List<Object> sortedKeys = new ArrayList<>();
        for (Object key : histogram) {
            sortedKeys.add(key);
        }

        sortedKeys.sort((k1, k2) -> {
            if (k1 instanceof Comparable && k2 instanceof Comparable) {
                return ((Comparable) k1).compareTo((Comparable) k2);
            }
            return 0;
        });

        // Agregar datos ordenados al dataset
        for (Object key : sortedKeys) {
            dataset.addValue(histogram.count(key), histogram.legend(), key.toString());
        }

        return dataset;
    }
}
