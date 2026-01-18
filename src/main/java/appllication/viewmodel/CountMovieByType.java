package appllication.viewmodel;

import domain.model.Movie;
import domain.viewmodel.HistogramStatistic;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CountMovieByType implements HistogramStatistic<String, Long> {
    @Override
    public Map<String, Long> execute(Stream<Movie> movies) {
        return movies
                .filter(m -> m.type() != null)
                .collect(Collectors.groupingBy(
                        m -> m.type(),
                        Collectors.counting()
                ));
    }
}
