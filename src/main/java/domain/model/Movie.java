package domain.model;

import java.util.Date;

public record Movie(
        String id,
        String type,
        String title,
        String OriginalTitle,
        Boolean isAdult,
        Integer releaseYear,
        Integer endYear,
        long duration,
        String genres) {
}
