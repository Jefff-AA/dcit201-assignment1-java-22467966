
/*
Name - Jephthah Akunnor Annor
Student ID - 22467966
Question: 3 - Polymorphism
*/

public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;

    // Constructor
    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for staff ID
    public String getStaffId() {
        return staffId;
    }

    // Calculate monthly pay
    public double calculatePay() {
        return monthlySalary;
    }

    // Return employee role
    public String getRole() {
        return "Salaried";
    }

    // Display employee details
    @Override
    public String toString() {
        return "Staff ID: " + getStaffId()
                + ", Name: " + getName()
                + ", Role: " + getRole()
                + ", Pay: GHS " + String.format("%.2f", calculatePay());
    }
}
