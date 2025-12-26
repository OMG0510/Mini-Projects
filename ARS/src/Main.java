import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Flight> flights = new ArrayList<>();
    static ArrayList<Reservation> reservations = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        flights.add(new Flight(101, "New York", "London", 5));
        flights.add(new Flight(102, "Delhi", "Paris", 3));
        flights.add(new Flight(103, "Tokyo", "Sydney", 4));

        while (true) {
            System.out.println("\n--- Airline Reservation System ---");
            System.out.println("1. View Flights");
            System.out.println("2. Book Flight");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Reservations");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewFlights();
                    break;
                case 2:
                    bookFlight();
                    break;
                case 3:
                    cancelReservation();
                    break;
                case 4:
                    viewReservations();
                    break;
                case 5:
                    System.out.println("Thank you!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void viewFlights() {
        for (Flight f : flights) {
            f.displayFlight();
        }
    }

    static void bookFlight() {
        System.out.print("Enter Passenger ID: ");
        int pid = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Flight ID: ");
        int fid = sc.nextInt();

        for (Flight f : flights) {
            if (f.getFlightId() == fid && f.getSeatsAvailable() > 0) {
                Passenger p = new Passenger(pid, name);
                f.bookSeat();
                reservations.add(new Reservation(p, f));
                System.out.println("Booking Successful!");
                return;
            }
        }
        System.out.println("Flight not available!");
    }

    static void cancelReservation() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations found!");
            return;
        }
        Reservation r = reservations.remove(0);
        r.getFlight().cancelSeat();
        System.out.println("Reservation cancelled.");
    }

    static void viewReservations() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations found!");
            return;
        }
        for (Reservation r : reservations) {
            r.displayReservation();
        }
    }
}
