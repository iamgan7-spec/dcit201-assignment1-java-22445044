// Name: Gerrard Noah | Student ID: 22445044 | Question 2
public class VipBus extends IntercityBus {
    private final boolean wifi;
    public VipBus(String reg, int capacity, String company, boolean wifi) {
        super(reg, capacity, company);
        this.wifi = wifi;
    }
    @Override public double calculateFare(double km) { return super.calculateFare(km) * 1.5; }
    @Override public String toString() {
        return getVehicleDetails() + " | Company: " + getCompany() + " | Wi-Fi: " + (wifi ? "Yes" : "No");
    }
}
