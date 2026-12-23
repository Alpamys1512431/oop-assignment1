//test class
public class FlightTest {
    public static void main(String[] args) {
        //normal cases:
        System.out.println();
        Flight almatyShymkent = new Flight("Almaty", "Shymkent", 40000, 100);
        check("normal: constructor saves all fields",
                almatyShymkent.getOrigin().equals("Almaty") &&
                        almatyShymkent.getDestination().equals("Shymkent") &&
                        almatyShymkent.getPrice() == 40000 && almatyShymkent.getPassengers() == 100);
        check("normal: second constructor sets 0 passengers",
                new Flight("Shymkent", "Tashkent", 67000).getPassengers() == 0);
        Flight booked = new Flight("Astana", "Dubai", 80000, 50);
        check("normal: booking 10 seats succeeds and adds passengers",
                booked.bookSeats(10) && booked.getPassengers() == 60);
        Flight discounted = new Flight("Astana", "Paris", 120000, 120);
        discounted.applyDiscount(50);
        check("normal: applying 50% discount succeeds and reduces the price",
                discounted.getPrice() == 60000);
        Airport airport = new Airport("Japan travels", 3);
        Flight toOsaka = new Flight("Almaty", "Osaka", 120000, 140);
        Flight toTokyo = new Flight("Astana", "Tokyo", 140000, 175);
        airport.add(toOsaka);
        airport.add(toTokyo);
        check("normal: add 2 flights", airport.size() == 2);
        check("normal: search by destination",
                airport.searchByDestination("Osaka").length == 1);
        check("normal: average price of 120 000 and 140 000 is 130 000",
                airport.averagePrice() == 130000);
        check("normal: remove by ID",
                airport.remove(toTokyo.getId()) && airport.size() == 1);
        check("normal: remove unknown id returns false",
                !airport.remove(-1));
        check("normal: same flight is not added twice",
                !airport.add(toOsaka) && airport.size() == 1);
        toOsaka.cancel();
        check("normal: cancelled flight is not counted",
                airport.totalPassengers() == 0);

        //boundary cases:
        System.out.println();
        check("boundary: price is zero",
                new Flight("A", "B", 0).getPrice() == 0);
        Flight full = new Flight("A", "B", 100, Flight.MAX_PASSENGERS);
        check("boundary: max amount of  passengers",
                full.getPassengers() == Flight.MAX_PASSENGERS);
        check("boundary: full flight cannot be booked and is not available",
                !full.bookSeats(1) && !full.isAvailable());
        check("boundary: booking exactly the remaining seats succeeds",
                new Flight("A", "B", 100, 190).bookSeats(10));
        check("boundary: huge booking is rejected",
                !new Flight("A", "B", 100, 100).bookSeats(Integer.MAX_VALUE));
        Airport emptyAirport = new Airport("Empty", 2);
        check("boundary: empty airport has average price 0 and no cheapest flight",
                emptyAirport.averagePrice() == 0 && emptyAirport.cheapestFlight() == null);
        Airport oneSeatAirport = new Airport("Small", 1);
        boolean firstAdded = oneSeatAirport.add(new Flight("A", "B", 100));
        boolean secondAdded = oneSeatAirport.add(new Flight("A", "B", 100));
        check("boundary: full airport rejects more flights",
                firstAdded && !secondAdded && oneSeatAirport.isFull());

        //invalid cases:
        System.out.println();
        try {
            new Flight("A", "B", -1);
            check("invalid: negative price is rejected", false);
        } catch (IllegalArgumentException ex) {
            check("invalid: negative price is rejected", true);
        }
        try {
            new Flight(" ", "B", 100);
            check("invalid: blank origin is rejected", false);
        } catch (IllegalArgumentException ex) {
            check("invalid: blank origin is rejected", true);
        }
        try {
            new Flight("A", "B", 100, Flight.MAX_PASSENGERS + 1);
            check("invalid: too many passengers is rejected", false);
        } catch (IllegalArgumentException ex) {
            check("invalid: too many passengers is rejected", true);
        }
        try {
            new Flight("A", "B", 10000).applyDiscount(101);
            check("invalid: discount over 100% is rejected", false);
        } catch (IllegalArgumentException ex) {
            check("invalid: discount over 100% is rejected", true);
        }
        try {
            new Airport("A", 0);
            check("invalid: airport with 0 capacity is rejected", false);
        } catch (IllegalArgumentException ex) {
            check("invalid: airport with 0 capacity is rejected", true);
        }
        try {
            new Flight("A", "B", 100).bookSeats(0);
            check("invalid: booking 0 seats is rejected", false);
        } catch (IllegalArgumentException ex) {
            check("invalid: booking 0 seats is rejected", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}
