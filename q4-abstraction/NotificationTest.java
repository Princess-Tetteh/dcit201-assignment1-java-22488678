/*
 * Name: Princess Akua Tetteh
 * Student ID: 22488678
 * Question: 4 - Abstraction
 */

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // Valid SMS notification
        service.addNotification(
            new SmsNotification("0241234567",
                "Your mobile money transaction was successful.")
        );

        // Long SMS notification (more than 160 characters)
        service.addNotification(
            new SmsNotification("0201234567",
                "This is a very long SMS message used to test the notification system. "
                + "It contains more than one hundred and sixty characters so that "
                + "we can confirm that the system charges for each part of the message.")
        );

        // Valid email notification
        service.addNotification(
            new EmailNotification("ama@example.com",
                "Your account has been successfully registered.")
        );

        // Invalid email notification
        service.addNotification(
            new EmailNotification("invalid-email",
                "This email should fail.")
        );

        // Valid push notification
        service.addNotification(
            new PushNotification("tok_123456789",
                "You have received a new notification.")
        );

        // Invalid SMS notification
        service.addNotification(
            new SmsNotification("12345",
                "This phone number is invalid.")
        );

        System.out.println("NOTIFICATION RESULTS");
        System.out.println("============================");

        double totalCost = service.sendAll();

        System.out.println("----------------------------");

        System.out.printf(
            "TOTAL NOTIFICATION COST: GHS %.2f%n",
            totalCost
        );

        System.out.println("\nSCHEDULED NOTIFICATIONS");
        System.out.println("============================");

        service.scheduleAll("2026-12-28 09:00");
    }
}