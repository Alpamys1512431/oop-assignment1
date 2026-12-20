public class FlightTest {
    public static void main(String[] args) {
        //normal case
        Flight a =  new Flight("Almaty", "Shymkent", 40000, 100);
        check("normal: constructor saves all fields",
                a.getOrigin().equals("Almaty") &&
                    a.getDestination().equals("Shymkent") &&
                    a.getPrice() == 40000 && a.getPassengers() == 100);
    }
    static void check(String name, boolean ok){
        System.out.println((ok ? "SUCCESS: " : "FAILURE: ") + name);
    }
}
