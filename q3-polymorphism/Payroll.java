// Name: Gerrard Noah | Student ID: 22445044 | Question 3
public class Payroll {
    public static double calculateTotal(Employee[] employees) {
        double total = 0;
        for (Employee employee : employees) total += employee.calculatePay();
        return total;
    }
    public static void printPayroll(Employee[] employees) {
        for (Employee employee : employees) {
            System.out.printf("ID: %s | Name: %s | Role: %s | Pay: GHS %.2f%n",
                employee.getEmployeeId(), employee.getName(), employee.getRole(), employee.calculatePay());
        }
        System.out.printf("%nTotal payroll: GHS %.2f%n", calculateTotal(employees));
    }
}
