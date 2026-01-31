package org.BookMyShow;

import org.BookMyShow.Controller.BookingController;
import org.BookMyShow.Controller.TheatreController;
import org.BookMyShow.Entity.*;
import org.BookMyShow.enums.SeatType;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

public class BookMyShowApp  {
        private TheatreController theatreController;
        private BookingController bookingController;

        public static void main(String[] args) {
            BookMyShowApp app = new BookMyShowApp();
            app.initialize();
            app.userFlow();
        }

    private void userFlow() {
        User user = new User(1234, "User1");
        System.out.println("User logged in: User1");

        Location location=new Location("Bangalore","Karnataka",411002);
        System.out.println("Selected Location: " + location.getCity());

        LocalDate selectedDate = LocalDate.now();
        System.out.println("Selected Date: " + selectedDate);

        Set<Movie> movieSet=theatreController.getMovies(location, selectedDate);
        for(Movie movie : movieSet)
            System.out.println(movie.getMovieName());

        Movie selectedMovie = movieSet.iterator().next(); //selecting first movie
        System.out.println("Selected Movie: " + selectedMovie.getMovieName());

        List<Theatre> theatres =theatreController.getTheatres(location,selectedMovie,selectedDate);
        System.out.println("Theatres available:");
        theatres.forEach(t -> System.out.println(" - " + t.getTheatreName()));

        Theatre selectedTheatre = theatres.get(0); //selecting first movie
        System.out.println("Selected theatre: " + selectedTheatre.getTheatreName());

        List<Show> shows =theatreController.getShows(selectedMovie,selectedDate,selectedTheatre);

        System.out.println("Shows available:");
        shows.forEach(s ->
                System.out.println(" - " + s.getStartTime())
        );

        // 8. User selects show
        Show selectedShow = shows.get(0);
        System.out.println("Selected Show Time: " + selectedShow.getStartTime());

        // 9. User selects seats
        List<Integer> selectedSeats = List.of(1, 2, 3);
        System.out.println("Selected Seats: " + selectedSeats);

        // 10. Booking + Payment
        Booking booking =
                bookingController.createBooking(
                        user,
                        selectedShow,
                        selectedSeats
                );

        System.out.println("BOOKING SUCCESSFUL");
        System.out.println("Booking ID: " + booking.getBookingId());

    }

    private void initialize() {
        theatreController=new TheatreController();
        bookingController=new BookingController();

        Movie baahubali = new Movie(1,"BAAHUBALI");
        Movie avengers = new Movie(2,"AVENGERS");

        Screen inoxScreen1 = new Screen(112, createSeats());
        Location location=new Location("Bangalore","Karnataka",411002);
        Theatre inoxTheatreBangalore = new Theatre(101,
                "INOX",
                location,
                List.of(inoxScreen1)
        );

        Screen pvrScreen1 = new Screen(113, createSeats());
        Location location1=new Location("Mumbai","Maharashtra",411003);
        Theatre pvrTheatreDelhi = new Theatre(102,
                "PVR",
                location1,
                List.of(pvrScreen1)
        );

        theatreController.addTheatre(inoxTheatreBangalore);
        theatreController.addTheatre(pvrTheatreDelhi);

        Show inoxMorningShowToday = new Show(
                baahubali,
                inoxScreen1,
                LocalDate.now(),
                LocalTime.of(8, 0)
        );

        Show inoxAfternoonShowToday = new Show(
                baahubali,
                inoxScreen1,
                LocalDate.now(),
                LocalTime.of(15, 0)
        );

        Show inoxEveningShowToday = new Show(
                avengers,
                inoxScreen1,
                LocalDate.now(),
                LocalTime.of(18, 0)
        );


        Show pvrMorningShowTomorrow = new Show(
                baahubali,
                pvrScreen1,
                LocalDate.now().plusDays(1),
                LocalTime.of(9, 0)
        );

        inoxScreen1.addShow(inoxMorningShowToday);
        inoxScreen1.addShow(inoxAfternoonShowToday);
        inoxScreen1.addShow(inoxEveningShowToday);
        pvrScreen1.addShow(pvrMorningShowTomorrow);

        }

    private List<Seat> createSeats() {
        List<Seat> seats = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            seats.add(new Seat(i, SeatType.SILVER));
        }
        return seats;

    }


}