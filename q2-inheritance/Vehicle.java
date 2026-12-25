
/*
Name: Jephthah Akunnor Annor
Student ID: 22467966
Question: 2 - Inheritance
*/

public class Vehicle {

    // Private fields
    private final String registrationNumber;
    private final int capacity;

    // Protected base fare
    protected double baseFare;

    // Constant rate per kilometre
    public static final double RATE_PER_KM = 1.50;

    // Constructor
    public Vehicle(String registrationNumber,
                   int capacity, double baseFare) {

        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    // Final getter for registration number
    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    // Getter for capacity
    public int getCapacity() {
        return capacity;
    }

    // Calculate normal vehicle fare
    public double calculateFare(double km) {
        return baseFare + RATE_PER_KM * km;
    }

    // Return vehicle details
    public String getDetails() {
        return "Reg: " + getRegistrationNumber()
                + " | Capacity: " + getCapacity();
    }
}

