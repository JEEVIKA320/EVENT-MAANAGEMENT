package eventmanagement;

import java.util.ArrayList;
import java.util.List;

public class Event {
    private int eventId;
    private String name;
    private String date;
    private String venue;
    private int capacity;
    private List<Attendee> attendees;

    public Event(int eventId, String name, String date, String venue, int capacity) {
        this.eventId = eventId;
        this.name = name;
        this.date = date;
        this.venue = venue;
        this.capacity = capacity;
        this.attendees = new ArrayList<>();
    }

    public int getEventId() {
        return eventId;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public String getVenue() {
        return venue;
    }

    public int getCapacity() {
        return capacity;
    }

    public void addAttendee(Attendee attendee) {
        if (attendees.size() < capacity) {
            attendees.add(attendee);
        } else {
            System.out.println("Event is at full capacity. Cannot add more attendees.");
        }
    }

    public List<Attendee> getAttendees() {
        return attendees;
    }
}