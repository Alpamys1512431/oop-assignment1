public class Flight {
    private static int nextId = 1;

    private final int id;
    private String origin;
    private String destination;
    private boolean cancelled;
    private double price;
    private int passengers;
    private final int MAX_PASSENGERS = 200;

    public Flight(String origin, String destination, double price, int passengers) {
        this.id = nextId++;
        this.origin = origin;
        this.destination = destination;
        this.price = price;
        this.passengers = passengers;
    }

    public Flight(String origin, String destination, double price) {
        this(origin, destination, price, 0);
    }
}
