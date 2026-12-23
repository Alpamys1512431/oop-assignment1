//container class
public class Airport {
    private final String name;
    private final Flight[] flights;
    private int count;

    public Airport(String name, int capacity) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Airport name must not be empty");
        }
        if (capacity <= 0) {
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

    //methods
    public boolean add(Flight flight) {
        if (flight == null) {
            throw new IllegalArgumentException("Flight must not be null");
        }
        if (isFull() || find(flight.getId()) != null) {
            return false;
        }
        flights[count] = flight;
        count++;
        return true;
    }

    public boolean remove(int id) {
        for (int i = 0; i < count; i++) {
            if (flights[i].getId() == id) {
                //shifting everything to the left
                for (int j = i; j < count - 1; j++) {
                    flights[j] = flights[j + 1];
                }
                flights[count - 1] = null; //clear the last cell
                count--;
                return true;
            }
        }
        return false;
    }

    public Flight find(int id) {
        for (int i = 0; i < count; i++) {
            if (flights[i].getId() == id) {
                return flights[i];
            }
        }
        return null;
    }

    public Flight[] searchByDestination(String destination) {
        if (destination == null || destination.isBlank()) {
            return new Flight[0];
        }
        //count matches
        int matches = 0;
        for (int i = 0; i < count; i++) {
            if (flights[i].getDestination().equalsIgnoreCase(destination)) {
                matches++;
            }
        }
        //fill
        Flight[] result = new Flight[matches];
        int index = 0;
        for (int i = 0; i < count; i++) {
            if (flights[i].getDestination().equalsIgnoreCase(destination)) {
                result[index] = flights[i];
                index++;
            }
        }
        return result;
    }

    //statistics and filters:
    public Flight[] getAvailableFlights() {
        int matches = 0;
        for (int i = 0; i < count; i++) {
            if (flights[i].isAvailable()) {
                matches++;
            }
        }
        Flight[] result = new Flight[matches];
        int index = 0;
        for (int i = 0; i < count; i++) {
            if (flights[i].isAvailable()) {
                result[index] = flights[i];
                index++;
            }
        }
        return result;
    }

    public double averagePrice() {
        if (isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += flights[i].getPrice();
        }
        return sum / count;
    }

    public int totalPassengers() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            if (!flights[i].isCancelled()) {
                total += flights[i].getPassengers();
            }
        }
        return total;
    }

    public Flight cheapestFlight() {
        Flight cheapest = null;
        if (isEmpty()) {
            return null;
        }
        for (int i = 0; i < count; i++) {
            if (!flights[i].isCancelled()
                    && (cheapest == null || flights[i].getPrice() < cheapest.getPrice())) {
                cheapest = flights[i];
            }
        }
        return cheapest;
    }

    public void printAll() {
        if (isEmpty()) {
            System.out.println("No flights");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(flights[i]);
        }
    }
}
