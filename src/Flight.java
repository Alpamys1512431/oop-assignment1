//main entity class
public class Flight {
    private static int nextId = 1;

    //private fields
    private final int id;
    private String origin;
    private String destination;
    private boolean cancelled;
    private double price;
    private int passengers;
    public static final int MAX_PASSENGERS = 200;

    //constructors:
    //main constructor
    public Flight(String origin, String destination, double price, int passengers) {
        this.id = nextId++;
        setOrigin(origin);
        setDestination(destination);
        setPrice(price);
        setPassengers(passengers);
        this.cancelled = false;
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
    public void setOrigin(String origin) {
        if (origin == null || origin.isBlank()) {
            throw new IllegalArgumentException("Origin must not be empty");
        }
        this.origin = origin;
    }
    public void setDestination(String destination) {
        if (destination == null || destination.isBlank()) {
            throw new IllegalArgumentException("Destination must not be empty");
        }
        this.destination = destination;
    }
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price must not be negative");
        }
        this.price = price;
    }
    public void setPassengers(int passengers) {
        if (passengers < 0 || passengers > MAX_PASSENGERS) {
            throw new IllegalArgumentException("Passengers must be greater than 0 and less than " + MAX_PASSENGERS);
        }
        this.passengers = passengers;
    }

    //behaviours
    public boolean bookSeats(int count){
        if (count <= 0){
            throw new IllegalArgumentException("Number of seats must be greater than 0");
        }
        if(cancelled || passengers + count > MAX_PASSENGERS){
            return false;
        }
        passengers += count;
        return true;
    }

    public void applyDiscount(double percent){
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Percent must be between 0 and 100");
        }
        price = price * (1 - percent / 100);
    }

    public int freeSeats(){
        if (cancelled) {
            return 0;
        }
        return MAX_PASSENGERS - passengers;
    }

    public boolean isAvailable(){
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
                + "KZT" + ", passengers: " + passengers + "/" + MAX_PASSENGERS
                + (cancelled ? ", cancelled" : "");
    }
}
