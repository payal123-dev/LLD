package org.BookMyShow.Service;

import org.BookMyShow.Entity.*;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class TheatreService {

    private final Map<Location,List<Theatre>> locationTheatreMap=new HashMap<>();
    public void addTheatre(Theatre theatre)
    {
        locationTheatreMap.computeIfAbsent(theatre.getLocation(),t->new ArrayList<>()).add(theatre);
    }

    public Set<Movie> getMovies(Location location, LocalDate localDate)
    {
        Set<Movie> movieSet=new HashSet<>();
        for(Theatre theatre:locationTheatreMap.get(location))
        {
            for(Screen screen:theatre.getScreensList())
            {
                for(Show show:screen.getShows(localDate))
                {
                    movieSet.add(show.getMovie());
                }
            }
        }

        return movieSet;
    }

    public List<Theatre> getTheatres(Location location,Movie movie,LocalDate date)
    {
        List<Theatre> theatreList=new ArrayList<>();
        List<Theatre> theatres=locationTheatreMap.getOrDefault(location,List.of());
        return  theatres.stream()
                .filter(t -> t.getScreensList().stream()
                        .anyMatch(s -> s.getShows(date).stream()
                                .anyMatch(show -> show.getMovie().equals(movie)))).collect(Collectors.toList());


    }


    public List<Show> getShows(Theatre theatre,Movie movie,LocalDate localDate)
    {
        List<Show> shows=new ArrayList<>();
        for(Screen screen:theatre.getScreensList())
        {
            for(Show show:screen.getShows(localDate))
            {
                if(show.getMovie().equals(movie))
                    shows.add(show);
            }
        }

        return shows;
    }
 }
