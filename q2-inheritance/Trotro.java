// Name: Gerrard Noah | Student ID: 22445044 | Question 2
public class Trotro extends Vehicle {
    private final String route;
    public Trotro(String reg, int capacity, String route) {
        super(reg, capacity);
        this.route = route;
    }
    @Override public double calculateFare(double km) { return 5.0 + 0.8 * km; }
    @Override public String toString() { return getVehicleDetails() + " | Route: " + route; }
}
