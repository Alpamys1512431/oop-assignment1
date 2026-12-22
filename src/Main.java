//demonstration of Flight and Airport:

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Flight f1 = new Flight("Astana", "Moscow", 60000, 40);
        Flight f2 = new Flight("Almaty", "Istanbul", 50000);
        Flight f3 = new Flight("Almaty", "Sochi", 60000);
        Flight f4 = new Flight("Astana", "Rome", 100000, 190);
        Flight f5 = new Flight("Astana", "New Delhi", 90000, 100);
        Airport airport1 = new Airport("Italy travels", 3);
        Flight f6 = new Flight("Rome", "Moscow", 100000, 50);
        Flight f7 = new Flight("Rome", "Astana", 90000, 40);
        Flight f8 = new Flight("Rome", "New york", 170000, 200);
        f3.applyDiscount(25);
        f3.bookSeats(100);
        f2.cancel();
        airport1.add(f6);
        airport1.add(f7);
        airport1.add(f8);
        System.out.println(airport1.cheapestFlight());
        System.out.println(airport1.averagePrice());
        System.out.println(airport1.totalPassengers());
        System.out.println(Arrays.toString(airport1.getAvailableFlights()));
        airport1.printAll();
        System.out.println(f1);
        System.out.println(f2);
        System.out.println(f3);
        System.out.println("Free seats of f4: " +   f4.freeSeats());
        System.out.println("Is f5 available: " + f5.isAvailable());
    }
}