// Name: Gerrard Noah | Student ID: 22445044 | Question 2
public class IntercityBus extends Vehicle {
    private final String company;
    public IntercityBus(String reg, int capacity, String company) {
        super(reg, capacity);
        this.company = company;
    }
    @Override public double calculateFare(double km) { return 50.0 + 1.5 * km; }
    public String getCompany() { return company; }
    @Override public String toString() { return getVehicleDetails() + " | Company: " + company; }
}
