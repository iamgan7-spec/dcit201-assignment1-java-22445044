// Name: Gerrard Noah | Student ID: 22445044 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee ama = new Employee("ST001", "Ama Mensah", 5000);
        Employee[] staff = {
            ama,
            new HourlyEmployee("ST002", "Kojo Asare", 170, 25),
            new CommissionEmployee("ST003", "Esi Owusu", 2000, 10000, 0.05),
            new Intern("ST004", "Yaw Boateng", 1200)
        };
        Payroll.printPayroll(staff);
        System.out.printf("Default bonus (10%%) for Ama: GHS %.2f%n", ama.calculateBonus());
        System.out.printf("Custom bonus (15%%) for Ama: GHS %.2f%n", ama.calculateBonus(0.15));
        for (Employee e : staff) e.describeWork();
    }
}
