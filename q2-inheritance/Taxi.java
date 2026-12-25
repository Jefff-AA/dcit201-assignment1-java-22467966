
/*
Name: Jephthah Akunnor Annor
Student ID: 22467966
Question: 2 - Inheritance
*/

public class Taxi extends Vehicle {

    private boolean airConditioned;

    // Constructor
    public Taxi(String reg, double baseFare,
                boolean airConditioned) {

        super(reg, 4, baseFare);

        this.airConditioned = airConditioned;
    }

    // Calculate Taxi fare
    @Override
    public double calculateFare(double km) {

        double fare = super.calculateFare(km);

        if (airConditioned) {
            fare = fare * 1.20;
        }

        return fare;
    }

    // Display Taxi details
    @Override
    public String getDetails() {

        return super.getDetails()
                + " | A/C: "
                + (airConditioned ? "Yes" : "No");
    }
}

