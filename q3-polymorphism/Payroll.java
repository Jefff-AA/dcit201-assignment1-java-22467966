
/*
 * Name: Jephthah Akunnor Annor
 * Student ID: 22467966
 * Question: 3 - Polymorphism
 */

public class Payroll {

    // Calculate the total pay of all employees
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    // Calculate a 10% bonus
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    // Calculate a bonus using a given percentage
    // Example: 20 means 20%
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    // Describe the employee using instanceof pattern matching
    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {
            return hourly.getName() + " worked "
                    + hourly.getHoursWorked() + " hours.";
        }

        if (e instanceof CommissionEmployee commission) {
            return commission.getName() + " sold GHS "
                    + String.format("%.2f", commission.getSalesTotal())
                    + " worth of products.";
        }

        if (e instanceof Intern) {
            return e.getName() + " receives a fixed amount of GHS 1200.00.";
        }

        return e.getName() + " receives a fixed monthly salary of GHS "
                + String.format("%.2f", e.calculatePay()) + ".";
    }
}
