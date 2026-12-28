// Name: Gerrard Noah | Student ID: 22445044 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, "Madina - Legon"),
            new Taxi("GT-2222-24", 4, true),
            new IntercityBus("AS-3333-24", 45, "STC"),
            new VipBus("GT-4444-24", 30, "VIP Jeoun", true)
        };
        for (Vehicle v : vehicles) {
            System.out.println(v);
            System.out.printf("20 km fare: GHS %.2f%n%n", v.calculateFare(20));
        }
    }
}
