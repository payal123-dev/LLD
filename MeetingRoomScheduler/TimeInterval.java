package MeetingRoomScheduler;

import java.time.LocalDateTime;

public class TimeInterval {

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public TimeInterval(LocalDateTime startTime, LocalDateTime endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public boolean overlapsWith(TimeInterval timeInterval)
    {
        return !this.endTime.isBefore(timeInterval.startTime) && !this.startTime.isAfter(timeInterval.endTime);
    }
}
