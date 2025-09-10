package eventmanagement;

public class RegularTicket extends Ticket {

    public RegularTicket(int ticketId, int eventId, double price) {
        super(ticketId, eventId, "Regular", price);
    }

    @Override
    public void printTicketDetails() {
        System.out.println("Regular Ticket: " + getTicketId() + ", Event ID: " + getEventId() + ", Price: $" + getPrice());
    }

    @Override
    public double getTicketPrice() {
        return getPrice();  // Regular ticket is priced as is
    }
}