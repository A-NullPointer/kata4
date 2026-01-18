package appllication.persistence.deserialization;

import domain.model.MovieBuilder;
import domain.model.Movie;
import domain.persistence.deserialization.Parser;

import java.util.stream.Stream;

public class MovieParser implements Parser<Movie> {

    @Override
    public Stream<Movie> obtainAllMovies(Stream<String> lines) {
        return lines
                .skip(1)  // Saltar headers
                .map(this::parseMovie);
    }

    private Movie parseMovie(String line) {
        String[] fields = line.split("\t");

        return MovieBuilder.builder()
                .withId(fields[0])
                .withType(fields[1])
                .withTitle(fields[2])
                .withOriginalTitle(fields[3])
                .withIsAdult(parseBoolean(fields[4]))
                .withReleaseYear(parseYear(fields[5]))
                .withEndYear(parseYear(fields[6]))
                .withDuration(parseLong(fields[7]))
                .withGenres(fields[8])
                .build();
    }

    private Boolean parseBoolean(String value) {
        return (value != null && !value.equals("\\N"))
                ? "1".equals(value)
                : false;
    }

    private Integer parseYear(String yearStr) {
        if (yearStr == null || yearStr.equals("\\N")) {
            return null;
        }

        try {
            return Integer.parseInt(yearStr);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private long parseLong(String value) {
        if (value == null || value.equals("\\N")) {
            return 0L;
        }

        try {
            return Long.parseLong(value);
        } catch (NumberFormatException e) {
            return 0L;
        }
    }
}
