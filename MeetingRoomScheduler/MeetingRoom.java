package MeetingRoomScheduler;

import java.util.ArrayList;
import java.util.List;

public class MeetingRoom {

    private int roomId;
    private int capacity;
    private String roomName;
    private List<TimeInterval> bookedSlots;
    private Calendar calendar;


    public MeetingRoom(int id, String name, int capacity) {
        this.roomId = id;
        this.capacity = capacity;
        this.roomName = name;
        this.bookedSlots = new ArrayList<>();
        this.calendar = new Calendar();
    }



    public void viewCalendar() {
        System.out.println("\n===>>> Displaying Meeting " + this.roomName + "'s calendar for the day:");
        System.out.println(calendar);
    }

    public int getRoomId() {
        return roomId;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getRoomName() {
        return roomName;
    }

    public List<TimeInterval> getBookedSlots() {
        return bookedSlots;
    }

    public Calendar getCalendar() {
        return calendar;
    }

    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public void addBookedSlot(TimeInterval bookedSlot) {
        bookedSlots.add(bookedSlot);
    }

    public void removeBookedSlot(TimeInterval bookedSlot) {
        bookedSlots.remove(bookedSlot);
    }
    public void setCalendar(Calendar calendar) {
        this.calendar = calendar;
    }

    public boolean isAvailableFor(TimeInterval interval, int requiredCapacity) {
        if (requiredCapacity > this.capacity) return false;
        for (TimeInterval timeInterval : bookedSlots) if (timeInterval.overlapsWith(interval)) return false;
        return true;
    }

}
