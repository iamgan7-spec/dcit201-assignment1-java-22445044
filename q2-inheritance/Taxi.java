// Name: Gerrard Noah | Student ID: 22445044 | Question 2
public class Taxi extends Vehicle {
    private final boolean airConditioned;
    public Taxi(String reg, int capacity, boolean airConditioned) {
        super(reg, capacity);
        this.airConditioned = airConditioned;
    }
    @Override public double calculateFare(double km) {
        double fare = 10.0 + 1.5 * km;
        return airConditioned ? fare * 1.2 : fare;
    }
    @Override public String toString() {
        return getVehicleDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}
