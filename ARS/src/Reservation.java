public class Reservation {
    private final Passenger passenger;
    private final Flight flight;

    public Reservation(Passenger passenger, Flight flight) {
        this.passenger = passenger;
        this.flight = flight;
    }

    public void displayReservation() {
        System.out.println("Passenger: " + passenger.getName() +
                " | Flight ID: " + flight.getFlightId() +
                " | Route: " + flight.getSource() + " -> " + flight.getDestination());
    }

    public Flight getFlight() {
        return flight;
    }
}
