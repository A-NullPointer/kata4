package domain.model;

public class MovieBuilder implements Builder<Movie> {

    private String id;
    private String type;
    private String title;
    private String OriginalTitle;
    private Boolean isAdult;
    private Integer releaseYear;
    private Integer endYear;
    private long duration;
    private String genres;

    public static MovieBuilder builder() {
        return new MovieBuilder();
    }

    public MovieBuilder withId(String id) {
        this.id = id;
        return this;
    }
    public MovieBuilder withType(String type) {
        this.type = type;
        return this;
    }

    public MovieBuilder withTitle(String title) {
        this.title = title;
        return this;
    }

    public MovieBuilder withOriginalTitle(String OriginalTitle) {
        this.OriginalTitle = OriginalTitle;
        return this;
    }

    public MovieBuilder setIsAdult(){
        this.isAdult = true;
        return this;
    }

    public MovieBuilder withIsAdult(Boolean isAdult) {
        this.isAdult = isAdult;
        return this;
    }

    public MovieBuilder withIsAdultFromString(String isAdultStr){
        this.isAdult = true ? isAdultStr.equals("1") : false;
        return this;
    }

    public MovieBuilder withReleaseYear(Integer releaseYear) {
        this.releaseYear = releaseYear;
        return this;
    }

    public MovieBuilder withEndYear(Integer endYear) {
        this.endYear = endYear;
        return this;
    }

    public MovieBuilder withDuration(long duration) {
        this.duration = duration;
        return this;
    }

    public MovieBuilder withGenres(String genres) {
        this.genres = genres;
        return this;
    }

    @Override
    public Movie build() {
        return new Movie(this.id,
                this.type,
                this.title,
                this.OriginalTitle,
                this.isAdult,
                this.releaseYear,
                this.endYear,
                this.duration,
                this.genres);
    }
}
