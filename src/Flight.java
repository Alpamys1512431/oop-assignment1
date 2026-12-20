public class Flight {
    private static int nextId = 1;

    //private fields
    private final int id;
    private String origin;
    private String destination;
    private boolean cancelled;
    private double price;
    private int passengers;
    private final int MAX_PASSENGERS = 200;

    //constructors:
    //main constructor
    public Flight(String origin, String destination, double price, int passengers) {
        this.id = nextId++;
        this.origin = origin;
        this.destination = destination;
        this.price = price;
        this.passengers = passengers;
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
}
