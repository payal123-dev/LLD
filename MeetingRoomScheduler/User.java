package MeetingRoomScheduler;

public class User {
    private String uname;
    private String email;
    private Calendar calendar;
    private ParticipantType participantType;


    public User( String uname, String email, ParticipantType participantType) {
        this.uname = uname;
        this.email = email;
        this.calendar = new Calendar();
        this.participantType = participantType;
    }

    public void viewCalendar()
    {
        System.out.println("\n===>>> Displaying " + this.uname + "'s calendar for the day:");
        System.out.println(calendar);
    }

    public void respondToInvitation(User participant,Meeting meeting,ParticipantResponse response)
    {
        meeting.getAttendees().put(participant,response);
        System.out.println("User: "+participant.uname+" responded "+response);
        if(response==ParticipantResponse.ACCEPTED)
            this.calendar.addMeeting(meeting);
        else if(response==ParticipantResponse.DECLINED)
            this.calendar.removeMeeting(meeting);
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCalendar(Calendar calendar) {
        this.calendar = calendar;
    }

    public void setParticipantType(ParticipantType participantType) {
        this.participantType = participantType;
    }

    public String getUname() {
        return uname;
    }

    public String getEmail() {
        return email;
    }

    public Calendar getCalendar() {
        return calendar;
    }

    public ParticipantType getParticipantType() {
        return participantType;
    }

    @Override
    public String toString() {
        return "User [uname=" + uname + ", email=" + email + ", calendar=" + calendar + ", participantType=" + participantType + "]";
    }

}
