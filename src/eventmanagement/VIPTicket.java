package eventmanagement;

public class VIPTicket extends Ticket {

    public VIPTicket(int ticketId, int eventId, double price) {
        super(ticketId, eventId, "VIP", price);
    }

    @Override
    public void printTicketDetails() {
        System.out.println("VIP Ticket: " + getTicketId() + ", Event ID: " + getEventId() + ", Price: $" + getPrice());
    }

    @Override
    public double getTicketPrice() {
        return getPrice() * 1.5;  // VIP tickets are 1.5 times the original price
    }
}