
/*
Name: Jephthah Akunnor Annor
Student ID: 22467966
Question: 2 - Inheritance
*/

public class VipBus extends IntercityBus {

    private boolean hasWifi;

    // Constructor
    public VipBus(String registrationNumber,
                  int capacity, double baseFare,
                  String company, boolean hasWifi) {

        super(registrationNumber, capacity,
              baseFare, company);

        this.hasWifi = hasWifi;
    }

    // Calculate VIP Bus fare
    @Override
    public double calculateFare(double km) {

        return 1.5 * super.calculateFare(km);
    }

    // Display VIP Bus details
    @Override
    public String getDetails() {

        return super.getDetails()
                + " | Wi-Fi: "
                + (hasWifi ? "Yes" : "No");
    }
}
