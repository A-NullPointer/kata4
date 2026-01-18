package appllication.persistence.io;

import domain.model.Movie;
import domain.persistence.io.Loader;
import domain.persistence.deserialization.Parser;
import domain.persistence.io.Reader;

import java.util.stream.Stream;

public class MovieLoader implements Loader {
    private final Reader reader;
    private final Parser parser;

    public MovieLoader(Reader reader, Parser parser) {
        this.reader = reader;
        this.parser = parser;
    }

    @Override
    public Stream<Movie> loadAll() {
        Stream<String> lines = reader.readAllLines();
        return parser.obtainAllMovies(lines);
    }
}
