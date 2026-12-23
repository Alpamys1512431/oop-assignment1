//test class
public class FlightTest {
    public static void main(String[] args) {
        //normal cases:
        System.out.println();
        Flight a =  new Flight("Almaty", "Shymkent", 40000, 100);
        check("normal: constructor saves all fields",
                a.getOrigin().equals("Almaty") &&
                    a.getDestination().equals("Shymkent") &&
                    a.getPrice() == 40000 && a.getPassengers() == 100);
        Flight b =  new Flight("Shymkent", "Tashkent", 67000);
        check("normal: second constructor sets 0 passengers", b.getPassengers() == 0);
        Flight c =  new Flight("Astana", "Dubai", 80000, 50);
        check("normal: booking 10 seats succeeds and adds passengers",
                c.bookSeats(10) && c.getPassengers() == 60);
        Flight d =  new Flight("Astana", "Paris", 120000, 120);
        d.applyDiscount(50);
        check("normal: applying 50% discount succeeds and reduces the price",
                d.getPrice() == 60000);
        Airport airport = new Airport("Japan travels", 3);
        Flight e =  new Flight("Almaty", "Osaka", 120000, 140);
        Flight f = new Flight("Astana", "Tokyo", 140000, 175);
        airport.add(e);
        airport.add(f);
        check("normal: add 2 flights", airport.size() == 2);
        check("normal: search by destination",
                airport.searchByDestination("Osaka").length == 1);
        check("normal: average price of 120 000 and 140 000 is 130 000",
                airport.averagePrice() == 130000);
        check("normal: remove by ID",
                airport.remove(f.getId()) && airport.size() == 1);

        //boundary cases:
        System.out.println();
        Flight g = new Flight("A", "B", 0);
        check("boundary: price is zero", g.getPrice() == 0);
        Flight h = new Flight("A", "B", 100, Flight.MAX_PASSENGERS);
        check("boundary: max amount of  passengers", h.getPassengers() == Flight.MAX_PASSENGERS);
        Flight i = new Flight("A", "B", 100, Flight.MAX_PASSENGERS);
        check("boundary: full flight cannot be booked and is not available",
                !i.bookSeats(1) && !i.isAvailable());
        Airport airport2 = new Airport("Empty", 2);
        check("boundary: empty airport has average price 0 and no cheapest flight",
                airport2.averagePrice() == 0 && airport2.cheapestFlight() == null);
        Airport airport3 = new Airport("Small", 1);
        boolean first = airport3.add(new Flight("A", "B", 100));
        boolean second = airport3.add(new Flight("A", "B", 100));
        check("boundary: full airport rejects more flights",
                first && !second && airport3.isFull());

        //invalid cases:
        System.out.println();
        try{
            new Flight("A", "B", -1);
            check("invalid: negative price is rejected", false);
        } catch (IllegalArgumentException ex){
            check("invalid: negative price is rejected", true);
        }
        try{
            new Flight(" ", "B", 100);
            check("invalid: blank origin is rejected", false);
        } catch (IllegalArgumentException ex){
            check("invalid: blank origin is rejected", true);
        }
        try{
            new Flight("A", "B", 100, Flight.MAX_PASSENGERS + 1);
            check("invalid: too many passengers is rejected", false);
        } catch(IllegalArgumentException ex){
            check("invalid: too many passengers is rejected", true);
        }
        try{
            new Flight("A", "B", 10000).applyDiscount(101);
            check("invalid: discount over 100% is rejected", false);
        } catch(IllegalArgumentException ex){
            check("invalid: discount over 100% is rejected", true);
        }
        try{
            new Airport("A", 0);
            check("invalid: airport with 0 capacity is rejected", false);
        } catch(IllegalArgumentException ex){
            check("invalid: airport with 0 capacity is rejected", true);
        }
    }

    static void check(String name, boolean ok){
        System.out.println((ok ? "SUCCESS: " : "FAILURE: ") + name);
    }
}
