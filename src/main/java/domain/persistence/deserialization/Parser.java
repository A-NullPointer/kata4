package domain.persistence.deserialization;

import domain.model.Movie;

import java.util.stream.Stream;

public interface Parser<T>{
    Stream<T> obtainAllMovies(Stream<String> stream);
}
