//test class
public class FlightTest {
    public static void main(String[] args) {
        //normal cases:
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
    }

    static void check(String name, boolean ok){
        System.out.println((ok ? "SUCCESS: " : "FAILURE: ") + name);
    }
}
