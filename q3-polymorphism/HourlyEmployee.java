
/*
 * Name: Jephthah Akunnor Annor
 * Student ID: 22467966
 * Question: 3 - Polymorphism
 */

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    // Constructor
    public HourlyEmployee(String name, String staffId,
                          double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    // Calculate hourly pay, including overtime
    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        } else {
            double normalPay = 160 * hourlyRate;
            double overtimeHours = hoursWorked - 160;
            double overtimePay = overtimeHours * hourlyRate * 1.5;

            return normalPay + overtimePay;
        }
    }

    // Return employee role
    @Override
    public String getRole() {
        return "Hourly";
    }

    // Getter for hours worked
    public double getHoursWorked() {
        return hoursWorked;
    }
}
