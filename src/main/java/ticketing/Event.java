package ticketing;

public class Event {
	private EventType type;
    private int availableSeats;
    private double price;

    public Event(EventType type, int availableSeats, double price) {
        this.type = type;
        this.availableSeats = availableSeats;
        this.price = price;
    }

    public EventType getType() {
        return type;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public double getPrice() {
        return price;
    }

    public void removeSeats(int quantity) {
        this.availableSeats -= quantity;
    }
}
