package domain.viewmodel;

import domain.model.Movie;

import java.util.Map;
import java.util.stream.Stream;

public interface HistogramStatistic<K, V> {
    Map<K, V> execute(Stream<Movie> movies);
}
