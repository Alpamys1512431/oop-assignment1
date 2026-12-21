public class Airport {
    private final String name;
    private final Flight[] flights;
    private int count;
    public Airport(String name, int capacity) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Airport name must not be empty");
        }
        if(capacity <= 0) {
            throw new IllegalArgumentException("Airport capacity must be greater than zero");
        }
        this.name = name;
        this.flights = new Flight[capacity];
        this.count = 0;
    }
    public String getName() {
        return name;
    }
    public int size() {
        return count;
    }
    public boolean isEmpty() {
        return count == 0;
    }
    public boolean isFull() {
        return count == flights.length;
    }

    public boolean add(Flight flight) {
        if (flight == null) {
            throw new IllegalArgumentException("Flight must not be null");
        }
        if (isFull()) {
            return false;
        }
        flights[count] = flight;
        count++;
        return true;
    }
}
