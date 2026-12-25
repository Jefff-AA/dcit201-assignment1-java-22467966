
/*
Name: Jephthah Akunnor Annor
Student ID: 22467966
Question: 2 - Inheritance
*/

public class VehicleTest {

    public static void main(String[] args) {

        // Create one of each vehicle type
        Vehicle[] vehicles = {

            new Trotro("GR-1234-24", 15, 5.00,
                       "Madina to Accra"),

            new Taxi("GR-5678-24", 10.00, true),

            new IntercityBus("GR-9012-24", 45, 20.00,
                             "STC"),

            new VipBus("GR-3456-24", 30, 30.00,
                       "VIP Jeoun", true)
        };

        // Calculate fares for a 20 km journey
        double distance = 20.0;

        System.out.println("===== TRANSPORT FARE REPORT =====");

        for (Vehicle vehicle : vehicles) {

            System.out.println("\nVehicle Details:");
            System.out.println(vehicle.getDetails());

            System.out.printf("Fare for %.1f km: GHS %.2f%n",
                    distance,
                    vehicle.calculateFare(distance));
        }
    }
}
