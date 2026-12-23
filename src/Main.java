//demonstration of Flight and Airport, no user input:
public class Main {

    public static void main(String[] args) {
        Airport airport = new Airport("Astana International", 4);

        //adding flights to airport
        System.out.println("Adding flights to " + airport.getName() + ":");
        Flight f1 = new Flight("Astana", "Almaty", 25000, 120);   // main constructor
        Flight f2 = new Flight("Astana", "Paris", 180000, 200);   // full flight
        Flight f3 = new Flight("Astana", "Almaty", 30000);        // second constructor, 0 passengers
        Flight f4 = new Flight("Almaty", "Istanbul", 95000, 50);
        Flight f5 = new Flight("Astana", "Dubai", 110000, 10);

        System.out.println("Add f1: " + airport.add(f1));
        System.out.println("Add f2: " + airport.add(f2));
        System.out.println("Add f3: " + airport.add(f3));
        System.out.println("Add f4: " + airport.add(f4));
        System.out.println("Add f5 (airport is full): " + airport.add(f5)); //airport has 4 capacity
        System.out.println("Airport full? " + airport.isFull());

        System.out.println();
        System.out.println("List of flights:");
        airport.printAll();

        //search
        System.out.println();
        System.out.println("Search flights:");
        Flight found = airport.find(f4.getId());
        System.out.println("Find by ID " + f4.getId() + ": " + found);
        System.out.println("Find by ID 999: " + airport.find(999));
        Flight[] toAlmaty = airport.searchByDestination("almaty");
        System.out.println("Flights to Almaty (" + toAlmaty.length + "):");
        for (Flight f : toAlmaty) {
            System.out.println("  " + f);
        }

        //flight behaviour methods
        System.out.println();
        System.out.println("Flight behaviour:");
        System.out.println("f1 free seats: " + f1.freeSeats());
        System.out.println("Book 30 seats on f1: " + f1.bookSeats(30));
        System.out.println("Book 100 seats on f1 (too many): " + f1.bookSeats(100));
        System.out.println("f1 after booking: " + f1);
        System.out.println("f2 available? " + f2.isAvailable());
        f3.applyDiscount(20);
        System.out.println("f3 after 20% discount: " + f3);
        f4.cancel();
        System.out.println("f4 after cancel: " + f4);
        System.out.println("Book 1 seat on cancelled f4: " + f4.bookSeats(1));
        System.out.println("Is f4 cancelled? " + f4.isCancelled());
        System.out.println("f1 route: " + f1.getOrigin() + " -> " + f1.getDestination());
        System.out.println("f1 price: " + f1.getPrice() + ", passengers: " + f1.getPassengers());
        f1.setPrice(27000);
        System.out.println("f1 new price: " + f1.getPrice());

        //statistics and filters
        System.out.println();
        System.out.println("Statistics and filters:");
        System.out.println("Average price: " + String.format("%.2f", airport.averagePrice()));
        System.out.println("Total passengers: " + airport.totalPassengers());
        System.out.println("Cheapest flight: " + airport.cheapestFlight());
        Flight[] available = airport.getAvailableFlights();
        System.out.println("Available flights (" + available.length + "):");
        for (Flight f : available) {
            System.out.println("  " + f);
        }

        //remove
        System.out.println();
        System.out.println("Remove:");
        System.out.println("Remove ID " + f2.getId() + ": " + airport.remove(f2.getId()));
        System.out.println("Remove ID 999: " + airport.remove(999));
        System.out.println("Add f1 again (duplicate): " + airport.add(f1));
        System.out.println("Flights left: " + airport.size());
        airport.printAll();

        //empty airport
        System.out.println();
        System.out.println("Empty airport:");
        Airport empty = new Airport("Small Airport", 2);
        System.out.println("Is empty? " + empty.isEmpty());
        System.out.println("Average price: " + empty.averagePrice());
        System.out.println("Cheapest flight: " + empty.cheapestFlight());
        System.out.println("Remove ID 1: " + empty.remove(1));
        empty.printAll();

        //validation
        System.out.println();
        System.out.println("Validation:");
        try {
            new Flight("Astana", "Almaty", -500, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            new Flight("", "Almaty", 1000, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            new Flight("Astana", "Almaty", 1000, 500);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            f1.applyDiscount(150);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        try {
            airport.add(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
        System.out.println("Program is still running.");
    }
}