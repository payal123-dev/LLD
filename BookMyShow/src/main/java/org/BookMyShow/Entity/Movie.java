package org.BookMyShow.Entity;

import java.util.Objects;

public class Movie {
    private final int movieId;
    private final String movieName;

    public Movie(int movieId, String movieName) {
        this.movieId = movieId;
        this.movieName = movieName;
    }

    public int getMovieId() {
        return movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Movie)) return false;
        Movie movie = (Movie) o;
        return getMovieId() == movie.getMovieId() && getMovieName().equals(movie.getMovieName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getMovieId(), getMovieName());
    }
}
