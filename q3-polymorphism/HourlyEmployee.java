// Name: Gerrard Noah | Student ID: 22445044 | Question 3
public class HourlyEmployee extends Employee {
    private final double hoursWorked;
    private final double hourlyRate;
    public HourlyEmployee(String id, String name, double hoursWorked, double hourlyRate) {
        super(id, name, 0);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }
    @Override public double calculatePay() {
        double regular = Math.min(hoursWorked, 160) * hourlyRate;
        double overtime = Math.max(0, hoursWorked - 160) * hourlyRate * 1.5;
        return regular + overtime;
    }
    @Override public String getRole() { return "Hourly"; }
    @Override public void describeWork() { System.out.println(getName() + " worked " + hoursWorked + " hours."); }
}
