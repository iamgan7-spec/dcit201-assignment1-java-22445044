// Name: Gerrard Noah | Student ID: 22445044 | Question 2
public class Vehicle {
    private final String registrationNumber;
    private final int capacity;

    public Vehicle(String registrationNumber, int capacity) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
    }

    public String getRegistrationNumber() { return registrationNumber; }
    public int getCapacity() { return capacity; }

    public double calculateFare(double distanceKm) {
        return 0.0;
    }

    public final String getVehicleDetails() {
        return "Reg: " + registrationNumber + " | Capacity: " + capacity;
    }
}
