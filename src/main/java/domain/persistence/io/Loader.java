package domain.persistence.io;

import domain.model.Movie;
import java.util.stream.Stream;

public interface Loader {
    Stream<Movie> loadAll();
}

