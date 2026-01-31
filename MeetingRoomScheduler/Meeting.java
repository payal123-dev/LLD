package MeetingRoomScheduler;

import java.util.Map;

public class Meeting {

    private String meetingId;
    private String subject;
    private TimeInterval timeInterval;
    private User organizer;
    private MeetingRoom meetingRoom;
    private Map<User,ParticipantResponse> attendees;

    public Meeting(String meetingId, String subject, TimeInterval timeInterval, User organizer, Map<User, ParticipantResponse> participnatMap, MeetingRoom room) {
        this.meetingId=meetingId;
        this.subject=subject;
        this.timeInterval=timeInterval;
        this.organizer=organizer;
        this.attendees=participnatMap;
        this.meetingRoom=room;
    }


    public String getMeetingId() {
        return meetingId;
    }

    public String getSubject() {
        return subject;
    }

    public TimeInterval getTimeInterval() {
        return timeInterval;
    }

    public User getOrganizer() {
        return organizer;
    }

    public MeetingRoom getMeetingRoom() {
        return meetingRoom;
    }

    public Map<User, ParticipantResponse> getAttendees() {
        return attendees;
    }

    public void setMeetingId(String meetingId) {
        this.meetingId = meetingId;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setTimeInterval(TimeInterval timeInterval) {
        this.timeInterval = timeInterval;
    }

    public void setOrganizer(User organizer) {
        this.organizer = organizer;
    }

    public void setMeetingRoom(MeetingRoom meetingRoom) {
        this.meetingRoom = meetingRoom;
    }

    public void setAttendees(Map<User, ParticipantResponse> attendees) {
        this.attendees = attendees;
    }
}
