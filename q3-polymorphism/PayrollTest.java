
/*
 * Name: Jephthah Akunnor Annor
 * Student ID: 22467966
 * Question: 3 - Polymorphism
 */

public class PayrollTest {

    public static void main(String[] args) {

        // Create one object of each employee type
        Employee employee1 = new Employee(
                "Ama Mensah", "ST001", 3000.00);

        Employee employee2 = new HourlyEmployee(
                "Kojo Mensah", "ST002", 20.00, 170);

        Employee employee3 = new CommissionEmployee(
                "Abena Owusu", "ST003", 2000.00, 10000.00, 0.05);

        Employee employee4 = new Intern(
                "Kwame Asare", "ST004");

        // Store all employees in one Employee array
        Employee[] staff = {
                employee1, employee2, employee3, employee4
        };

        // Print each employee
        System.out.println("===== STAFF PAYROLL =====");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        // Print total payroll
        System.out.println("\nTotal Payroll: GHS "
                + String.format("%.2f", Payroll.totalPayroll(staff)));

        // Test both bonus methods for one employee
        System.out.println("\n===== BONUS CALCULATIONS =====");

        System.out.println("10% Bonus for " + employee1.getName()
                + ": GHS "
                + String.format("%.2f",
                Payroll.calculateBonus(employee1)));

        System.out.println("20% Bonus for " + employee1.getName()
                + ": GHS "
                + String.format("%.2f",
                Payroll.calculateBonus(employee1, 20)));

        // Describe every employee
        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
