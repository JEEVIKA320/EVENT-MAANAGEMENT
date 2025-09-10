package eventmanagement;

public class EventAppMain {
    public static void main(String[] args) {
        EventService eventService = new EventService();
        Event event1 = new Event(1, "Music Concert", "2025-10-10", "Stadium", 200);
        Event event2 = new Event(2, "Tech Conference", "2025-11-15", "Convention Center", 500);
        eventService.createEvent(event1);
        eventService.createEvent(event2);
        Attendee attendee1 = new Attendee(1, "Jeevika", "jeevi@example.com");
        Attendee attendee2 = new Attendee(2, "Manjusree", "manju@example.com");
        Ticket vipTicket = new VIPTicket(101, 1, 150.0);
        Ticket regularTicket = new RegularTicket(102, 2, 100.0);
        eventService.sellTicket(vipTicket, attendee1);
        eventService.sellTicket(regularTicket, attendee2);
        eventService.rsvp(1); 
        eventService.rsvp("Manjusree", "manju@example.com");
        eventService.checkIn(1);  
        eventService.checkIn(2); 
        eventService.printTicketDetails();
        eventService.generateRevenueReport();
    }
}
