package MeetingRoomScheduler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

public class MeetingScheduler {

    List<MeetingRoom> meetngRoomList;
    Map<Integer, ReentrantLock> roomLockList=new HashMap<>();

    public MeetingScheduler(List<MeetingRoom> rooms) {
        this.meetngRoomList = rooms;
        for(int i=0;i<rooms.size();i++)
        {
            ReentrantLock reentrantLock=new ReentrantLock();
            roomLockList.put(rooms.get(i).getRoomId(),reentrantLock);
        }
    }

    public Meeting scheduleMeeting(User organizer, Map<User,ParticipantResponse> participnatMap,String subject, TimeInterval timeInterval)
    {
        MeetingRoom room=checkForAvaialbleRooms(timeInterval,participnatMap.size());
        if (room == null) {
            System.out.println("===>>> No available meeting room");
            return null;
        }
        System.out.println("\n===>>> Available meeting room found");
        // Create meeting
        Meeting meeting = new Meeting(getMeetingId(), subject, timeInterval,organizer, participnatMap, room);

//        organizer.getCalendar().addMeeting(meeting);
//        for(User user:participnatMap.keySet())
//        {
//            user.getCalendar().addMeeting(meeting);
//        }

        bookSlot(room,meeting);
        notifyParticipantWithInvites(meeting);
        simulateUserResponsesForInvites(meeting);
        System.out.println("[+] Meeting scheduled successfully!!");

        return meeting;
    }

    public void cancelMeeting(Meeting meeting) {
        System.out.println("\n===>>> Cancelling meeting: " + meeting.getMeetingId() + " - " + meeting.getSubject());
        releaseSlot(meeting.getMeetingRoom(), meeting);

        // Notify participants
        notifyParticipantsAboutMeetingCancellation(meeting);
    }

    private void notifyParticipantsAboutMeetingCancellation(Meeting meeting) {
        Notification notification = new Notification(1, "Meeting Cancelled:: " + meeting.getSubject());
        meeting.getOrganizer().getCalendar().removeMeeting(meeting);
        for (User user : meeting.getAttendees().keySet()) {
            user.getCalendar().removeMeeting(meeting);
            notification.sendCancelMeetingNotification(user, meeting);
        }

    }

    private void releaseSlot(MeetingRoom meetingRoom, Meeting meeting) {
        meetingRoom.removeBookedSlot(meeting.getTimeInterval());
        meetingRoom.getCalendar().removeMeeting(meeting);
    }


    private void notifyParticipantWithInvites(Meeting meeting) {
        Notification notification = new Notification(1, "Meeting Invitation: " + meeting.getSubject());
        meeting.getOrganizer().getCalendar().addMeeting(meeting);
        for (User user : meeting.getAttendees().keySet()) {
            user.getCalendar().addMeeting(meeting);
            notification.sendMeetingInviteNotification(user, meeting);
        }

    }

    private void simulateUserResponsesForInvites(Meeting meeting) {
        for (User user : meeting.getAttendees().keySet()) {
            user.respondToInvitation(user, meeting, ParticipantResponse.ACCEPTED);
        }
    }


    private void bookSlot(MeetingRoom room, Meeting meeting) {
        ReentrantLock reentrantLock=roomLockList.get(room.getRoomId());
        try{

            reentrantLock.lock();
            room.addBookedSlot(meeting.getTimeInterval());
            room.getCalendar().addMeeting(meeting);
        }finally {
            reentrantLock.unlock();
        }


    }


    private MeetingRoom checkForAvaialbleRooms(TimeInterval timeInterval, int size) {
        for(MeetingRoom meetingRoom:meetngRoomList)
        {
            if(meetingRoom.isAvailableFor(timeInterval,size))
                return meetingRoom;

        }

        return null;
    }
    private String getMeetingId() {
        String str = String.valueOf(System.currentTimeMillis());
        return "MTS-" + str.substring(9, 13);
    }


}
