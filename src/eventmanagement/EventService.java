package eventmanagement;

import java.util.ArrayList;
import java.util.List;

public class EventService {
    private List<Event> events;
    private List<Ticket> tickets;

    public EventService() {
        this.events = new ArrayList<>();
        this.tickets = new ArrayList<>();
    }

    public void createEvent(Event event) {
        events.add(event);
    }

    public void sellTicket(Ticket ticket, Attendee attendee) {
        for (Event event : events) {
            if (event.getEventId() == ticket.getEventId()) {
                event.addAttendee(attendee);
                ticket.sell();
                tickets.add(ticket);
                System.out.println("Ticket sold to " + attendee.getName());
                return;
            }
        }
        System.out.println("Event not found for ticket sale.");
    }

    public void rsvp(int attendeeId) {
        for (Event event : events) {
            for (Attendee attendee : event.getAttendees()) {
                if (attendee.getAttendeeId() == attendeeId) {
                    System.out.println("RSVP confirmed for " + attendee.getName());
                    return;
                }
            }
        }
        System.out.println("Attendee not found.");
    }

    public void rsvp(String name, String email) {
        for (Event event : events) {
            for (Attendee attendee : event.getAttendees()) {
                if (attendee.getName().equals(name) && attendee.getEmail().equals(email)) {
                    System.out.println("RSVP confirmed for " + attendee.getName());
                    return;
                }
            }
        }
        System.out.println("Attendee not found.");
    }

    public void checkIn(int attendeeId) {
        for (Event event : events) {
            for (Attendee attendee : event.getAttendees()) {
                if (attendee.getAttendeeId() == attendeeId) {
                    attendee.checkIn();
                    return;
                }
            }
        }
    }

    public void generateRevenueReport() {
        double totalRevenue = 0;
        for (Ticket ticket : tickets) {
            totalRevenue += ticket.getTicketPrice();
        }
        System.out.println("Total Revenue: $" + totalRevenue);
    }

    public void printTicketDetails() {
        for (Ticket ticket : tickets) {
            ticket.printTicketDetails();
        }
    }
}