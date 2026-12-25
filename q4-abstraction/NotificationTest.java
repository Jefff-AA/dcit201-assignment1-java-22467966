
// Name: Jephthah Akunnor Annor
// Student ID: 22467966
// Question 4: Abstraction

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service =
                new NotificationService();

        // Create an SMS notification
        SmsNotification sms = new SmsNotification(
                "0241234567",
                "Your examination results are ready."
        );

        // Create an email notification
        EmailNotification email = new EmailNotification(
                "student@gmail.com",
                "Your assignment has been received successfully."
        );

        // Create a push notification
        PushNotification push = new PushNotification(
                "tok_1234567890",
                "You have a new notification."
        );

        // Create an invalid SMS notification
        SmsNotification invalidSms = new SmsNotification(
                "12345",
                "This is an invalid phone number."
        );

        // Create an SMS longer than 160 characters
        String longMessage = "This is a long SMS message. "
                .repeat(12);

        SmsNotification longSms = new SmsNotification(
                "0201234567",
                longMessage
        );

        // Add all notifications
        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);
        service.add(longSms);

        // Send all notifications
        System.out.println("===== SENDING NOTIFICATIONS =====");

        double totalCost = service.sendAll();

        System.out.printf(
                "%nTotal Notification Cost: GHS %.2f%n",
                totalCost
        );

        // Schedule valid notifications
        System.out.println("\n===== SCHEDULING NOTIFICATIONS =====");

        service.scheduleAll("2026-12-26 10:00 AM");
    }
}
