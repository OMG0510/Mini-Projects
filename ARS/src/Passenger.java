public class Passenger {
    private final int passengerId;
    private final String name;

    public Passenger(int passengerId, String name) {
        this.passengerId = passengerId;
        this.name = name;
    }

    public int getPassengerId() {
        return passengerId;
    }

    public String getName() {
        return name;
    }
}
