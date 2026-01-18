package appllication.viewmodel;

import domain.model.Movie;
import domain.viewmodel.HistogramStatistic;

import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CountMoviesByDecade implements HistogramStatistic<Integer, Long> {


    @Override
    public Map<Integer, Long> execute(Stream<Movie> movies) {
        return movies
                .filter(m -> m.releaseYear() != null)
                .collect(Collectors.groupingBy(
                        m -> (m.releaseYear() / 10) * 10,
                        Collectors.counting()
                ));
    }
}
