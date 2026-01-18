package appllication.control;

import appllication.persistence.io.MovieLoader;
import appllication.persistence.deserialization.MovieParser;
import appllication.persistence.io.ZipFromUrlReader;
import appllication.view.Desktop;
import appllication.view.HistogramMap;
import domain.model.Movie;
import domain.persistence.io.Loader;
import domain.viewmodel.HistogramStatistic;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.jfree.chart.ChartFactory.createHistogram;

public class MovieController {
    private final String dataUrl;
    private final HistogramStatistic histogram;
    private final int max;

    public MovieController(String dataUrl, HistogramStatistic histogram, int max) {
        this.dataUrl = dataUrl;
        this.histogram = histogram;
        this.max = max;
    }

    public void run() {
        try {
            Loader loader = createLoader();
            List<Movie> movies = loader.loadAll()
                    .limit(max)
                    .collect(Collectors.toUnmodifiableList());

            Map<?, Long> histogramStatistic = histogram.execute(movies.stream());
            showStatistics(histogramStatistic);
            displayHistogram(histogramStatistic);

            //processMovies(movies);
        } catch (MalformedURLException e) {
            throw new RuntimeException("URL inválida: " + dataUrl, e);
        }
    }

    private void displayHistogram(Map<?, Long> histogramStatistic) {
        HistogramMap histogram = createHistogram(histogramStatistic);
        Desktop.create().display(histogram);
    }

    private HistogramMap createHistogram(Map<?, Long> data) {
        String statisticName = histogram.getClass().getSimpleName();

        if (statisticName.contains("Decade")) {
            return new HistogramMap(
                    "Movies by Decade",
                    "Decade",
                    "Number of Movies",
                    "Movies",
                    data
            );
        } else if (statisticName.contains("Type")) {
            return new HistogramMap(
                    "Movies by Type",
                    "Type",
                    "Number of Movies",
                    "Movies",
                    data
            );
        } else {
            return new HistogramMap(
                    "Movie Statistics",
                    "Category",
                    "Count",
                    "Movies",
                    data
            );
        }
    }

    private void showStatistics(Map<?, Long> histogramStatistic) {
        histogramStatistic.entrySet().stream()
                .sorted(Comparator.comparing(e -> (Comparable) e.getKey()))
                .forEach(entry -> System.out.println(entry));

    }

    private Loader createLoader() throws MalformedURLException {
        URL url = new URL(dataUrl);
        ZipFromUrlReader reader = new ZipFromUrlReader(url);
        MovieParser parser = new MovieParser();
        return new MovieLoader(reader, parser);
    }

    private void processMovies(Stream<Movie> movies) {
        movies.limit(10)
                .forEach(movie -> System.out.println(
                        movie.id() + " - " + movie.title() + " (" + movie.releaseYear() + ")"
                ));
    }
}
