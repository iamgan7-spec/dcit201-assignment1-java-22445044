// Name: Gerrard Noah | Student ID: 22445044 | Question 3
public class Intern extends Employee {
    private final double stipend;
    public Intern(String id, String name, double stipend) {
        super(id, name, 0);
        this.stipend = stipend;
    }
    @Override public double calculatePay() { return stipend; }
    @Override public String getRole() { return "Intern"; }
    @Override public void describeWork() { System.out.println(getName() + " is on a fixed stipend."); }
}
