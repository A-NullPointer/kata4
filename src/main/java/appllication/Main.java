package appllication;

import appllication.control.MovieController;
import appllication.viewmodel.CountMovieByType;
import appllication.viewmodel.CountMoviesByDecade;
import domain.model.Movie;
import domain.model.MovieBuilder;

public class Main {
    public static void main(String[] args) {
        String dataUrl = "https://datasets.imdbws.com/title.basics.tsv.gz";

        CountMovieByType countMovieByType = new CountMovieByType();
        CountMoviesByDecade countMoviesByDecade = new CountMoviesByDecade();

        MovieController controller = new MovieController(
                dataUrl,
                countMovieByType,
                500000);

        controller.run();
    }
}
