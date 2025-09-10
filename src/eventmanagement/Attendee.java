package eventmanagement;

public class Attendee {
    private int attendeeId;
    private String name;
    private String email;
    private boolean checkedIn;

    public Attendee(int attendeeId, String name, String email) {
        this.attendeeId = attendeeId;
        this.name = name;
        this.email = email;
        this.checkedIn = false;
    }

    public int getAttendeeId() {
        return attendeeId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public boolean isCheckedIn() {
        return checkedIn;
    }

    public void checkIn() {
        this.checkedIn = true;
        System.out.println(name + " has checked in.");
    }
}