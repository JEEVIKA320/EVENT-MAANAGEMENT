package eventmanagement;

public abstract class Ticket {
    private int ticketId;
    private int eventId;
    private String ticketType;
    private double price;
    private String status;

    public Ticket(int ticketId, int eventId, String ticketType, double price) {
        this.ticketId = ticketId;
        this.eventId = eventId;
        this.ticketType = ticketType;
        this.price = price;
        this.status = "Available"; // Default status
    }

    public int getTicketId() {
        return ticketId;
    }

    public int getEventId() {
        return eventId;
    }

    public String getTicketType() {
        return ticketType;
    }

    public double getPrice() {
        return price;
    }

    public String getStatus() {
        return status;
    }

    public void sell() {
        this.status = "Sold";
    }

    public abstract void printTicketDetails();
    public abstract double getTicketPrice();
}