package org.BookMyShow.Controller;

import org.BookMyShow.Entity.Location;
import org.BookMyShow.Entity.Movie;
import org.BookMyShow.Entity.Theatre;
import org.BookMyShow.Entity.Show;
import org.BookMyShow.Service.TheatreService;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public class TheatreController {

    private final TheatreService theatreService;

    public TheatreController() {
        this.theatreService = new TheatreService();
    }

    public void addTheatre(Theatre theatre) {
        theatreService.addTheatre(theatre);
    }

    public Set<Movie> getMovies(Location location, LocalDate date) {
        return theatreService.getMovies(location, date);
    }

    public List<Theatre> getTheatres(Location location, Movie movie, LocalDate date) {
        return theatreService.getTheatres(location, movie, date);
    }

    public List<Show> getShows(Movie movie, LocalDate date, Theatre theatre) {
        return theatreService.getShows(theatre,movie,date);
    }
}
