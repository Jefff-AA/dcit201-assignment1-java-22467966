
/*
Name - Jephthah Akunnor Annor
Student ID - 22467966
Question: 2 - Inheritance
*/

public class IntercityBus extends Vehicle {

    private String company;

    // Constructor
    public IntercityBus(String registrationNumber,
                        int capacity, double baseFare,
                        String company) {

        super(registrationNumber, capacity, baseFare);

        this.company = company;
    }

    // Return company name
    public String getCompany() {
        return company;
    }

    // Display Intercity Bus details
    @Override
    public String getDetails() {

        return super.getDetails()
                + " | Company: " + getCompany();
    }
}

