package org.BookMyShow.Entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Screen {

   private final int screenNo;
    private final List<Seat> seatList;
    private final Map<LocalDate, List<Show>> showsByDateTime = new HashMap<>();


    public Screen(int screenNo, List<Seat> seatList) {
        this.screenNo = screenNo;
        this.seatList = seatList;
    }

    public int getScreenNo() {
        return screenNo;
    }

    public List<Seat> getSeatList() {
        return seatList;
    }
    public boolean addShow(Show show)
    {
        showsByDateTime.computeIfAbsent(show.getShowDate(),d->new ArrayList<>()).add(show);
        return true;
    }

    public List<Show> getShows(LocalDate localDate)
    {
        return showsByDateTime.getOrDefault(localDate,List.of());
    }



}
