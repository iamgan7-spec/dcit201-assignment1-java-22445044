// Name: Gerrard Noah | Student ID: 22445044 | Question 3
public class Employee {
    private final String employeeId;
    private final String name;
    private final double monthlySalary;

    public Employee(String employeeId, String name, double monthlySalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.monthlySalary = monthlySalary;
    }
    public String getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    public double calculatePay() { return monthlySalary; }
    public String getRole() { return "Salaried"; }
    public double calculateBonus() { return calculatePay() * 0.10; }
    public double calculateBonus(double rate) { return calculatePay() * rate; }
    public void describeWork() { System.out.println(name + " receives a fixed monthly salary."); }
}
