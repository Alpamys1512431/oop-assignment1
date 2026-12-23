//main entity class
public final class Flight {
    public static final int MAX_PASSENGERS = 200;
    private static int nextId = 1;

    //private fields
    private final int id;
    private String origin;
    private String destination;
    private boolean cancelled;
    private double price;
    private int passengers;

    //constructors:
    //main constructor
    public Flight(String origin, String destination, double price, int passengers) {
        setOrigin(origin);
        setDestination(destination);
        setPrice(price);
        setPassengers(passengers);
        this.cancelled = false;
        this.id = nextId++;
    }

    //second constructor
    public Flight(String origin, String destination, double price) {
        this(origin, destination, price, 0);
    }

    //getters
    public int getId() {
        return id;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public double getPrice() {
        return price;
    }

    public int getPassengers() {
        return passengers;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    //setters
    private void setOrigin(String origin) {
        if (origin == null || origin.isBlank()) {
            throw new IllegalArgumentException("Origin must not be empty");
        }
        this.origin = origin;
    }

    private void setDestination(String destination) {
        if (destination == null || destination.isBlank()) {
            throw new IllegalArgumentException("Destination must not be empty");
        }
        this.destination = destination;
    }

    public void setPrice(double price) {
        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException("Price must be a non-negative number");
        }
        this.price = price;
    }

    private void setPassengers(int passengers) {
        if (passengers < 0 || passengers > MAX_PASSENGERS) {
            throw new IllegalArgumentException("Passengers must be between 0 and " + MAX_PASSENGERS);
        }
        this.passengers = passengers;
    }

    //behaviours
    public boolean bookSeats(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("Number of seats must be greater than 0");
        }
        if (cancelled || count > MAX_PASSENGERS - passengers) {
            return false;
        }
        passengers += count;
        return true;
    }

    public void applyDiscount(double percent) {
        if (Double.isNaN(percent) || percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Percent must be between 0 and 100");
        }
        price = price * (1 - percent / 100);
    }

    public int freeSeats() {
        if (cancelled) {
            return 0;
        }
        return MAX_PASSENGERS - passengers;
    }

    public boolean isAvailable() {
        return !cancelled && passengers < MAX_PASSENGERS;
    }

    public void cancel() {
        cancelled = true;
    }

    //toString
    @Override
    public String toString() {
        return "Flight No." + id + ", origin: " + origin + ", destination: "
                + destination + ", price: " + String.format("%.2f", price)
                + " KZT" + ", passengers: " + passengers + "/" + MAX_PASSENGERS
                + (cancelled ? ", cancelled" : "");
    }
}
