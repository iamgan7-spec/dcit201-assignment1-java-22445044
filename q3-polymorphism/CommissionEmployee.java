// Name: Gerrard Noah | Student ID: 22445044 | Question 3
public class CommissionEmployee extends Employee {
    private final double baseSalary;
    private final double sales;
    private final double commissionRate;
    public CommissionEmployee(String id, String name, double baseSalary, double sales, double commissionRate) {
        super(id, name, 0);
        this.baseSalary = baseSalary;
        this.sales = sales;
        this.commissionRate = commissionRate;
    }
    @Override public double calculatePay() { return baseSalary + sales * commissionRate; }
    @Override public String getRole() { return "Commission"; }
    @Override public void describeWork() { System.out.println(getName() + " made sales of GHS " + sales + "."); }
}
