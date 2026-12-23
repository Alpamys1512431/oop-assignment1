Airport Flight Manager

IT-2611, Assignment 1, variant 4 (Flight / Airport).

What the program does:
Flight stores a route, price, passenger count and cancellation status. It validates input, books seats and applies discounts.
Airport keeps flights in an array: add, remove by ID, search, statistics and filters.
Main demonstrates the features without user input.
FlightTest runs normal, boundary and invalid checks.

How to run:
Requires JDK 11 or newer. From the project folder:
bash
javac -d out src/*.java
java -cp out Main
java -cp out FlightTest
