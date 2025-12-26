public class Flight {
    private final int flightId;
    private final String source;
    private final String destination;
    private int seatsAvailable;

    public Flight(int flightId, String source, String destination, int seatsAvailable) {
        this.flightId = flightId;
        this.source = source;
        this.destination = destination;
        this.seatsAvailable = seatsAvailable;
    }

    public int getFlightId() {
        return flightId;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public int getSeatsAvailable() {
        return seatsAvailable;
    }

    public void bookSeat() {
        seatsAvailable--;
    }

    public void cancelSeat() {
        seatsAvailable++;
    }

    public void displayFlight() {
        System.out.println("Flight ID: " + flightId +
                ", From: " + source +
                ", To: " + destination +
                ", Seats Available: " + seatsAvailable);
    }
}