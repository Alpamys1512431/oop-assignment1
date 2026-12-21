public class Main {
    public static void main(String[] args) {
        Flight f1 = new Flight("Astana", "Moscow", 60000, 40);
        Flight f2 = new Flight("Almaty", "Istanbul", 50000);
        Flight f3 = new Flight("Almaty", "Sochi", 60000);
        Flight f4 = new Flight("Astana", "Rome", 100000, 190);
        Flight f5 = new Flight("Astana", "New Delhi", 90000, 100);
        f3.applyDiscount(25);
        f3.bookSeats(100);
        f2.cancel();
        System.out.println(f1);
        System.out.println(f2);
        System.out.println(f3);
        System.out.println("Free seats of f4: " +   f4.freeSeats());
        System.out.println("Is f5 available: " + f5.isAvailable());
    }
}