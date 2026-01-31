package org.BookMyShow.Entity;

import org.BookMyShow.enums.SeatStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.concurrent.locks.ReentrantLock;

public class Show {
    private final Movie movie;
    private final LocalDate showDate;
    private final LocalTime startTime;

    private final Map<Integer, SeatStatus> seatStatusMap = new HashMap<>();
    private final Map<Integer, ReentrantLock> seatLocks = new HashMap<>();


    public Show(Movie movie,Screen screen, LocalDate showDate, LocalTime startTime) {
        this.movie = movie;
        this.showDate = showDate;
        this.startTime = startTime;

        for(Seat seat:screen.getSeatList())
        {
            seatStatusMap.put(seat.getSeatNo(), SeatStatus.AVAILABLE);
            seatLocks.put(seat.getSeatNo(), new ReentrantLock());
        }
    }

    public Movie getMovie() {
        return movie;
    }

    public LocalDate getShowDate() {
        return showDate;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public boolean lockSeats(List<Integer> seatIds) {
        List<ReentrantLock> acquiredLocks = null;
        try {
            List<Integer> sorted = new ArrayList<>(seatIds);

            Collections.sort(sorted);
            acquiredLocks = new ArrayList<>();
            for (int seatId : sorted) {
                ReentrantLock lock = seatLocks.get(seatId);
                lock.lock();
                acquiredLocks.add(lock);
            }

            for (int seatId : sorted) {
                if (seatStatusMap.get(seatId) != SeatStatus.AVAILABLE)
                    return false;
            }

            for (int seatId : sorted) {
                seatStatusMap.put(seatId, SeatStatus.LOCKED);
            }

            return true;
        } finally {
            for (ReentrantLock reentrantLock : acquiredLocks) {
                reentrantLock.unlock();
            }
        }

    }

    public void confirmSeats(List<Integer> seatIds)
    {
        for (int seatId : seatIds) {
            seatStatusMap.put(seatId, SeatStatus.BOOKED);
        }
    }

    public void releaseSeats(List<Integer> seatIds) {
        for (int seatId : seatIds) {
            seatStatusMap.put(seatId, SeatStatus.AVAILABLE);
        }
    }

}
