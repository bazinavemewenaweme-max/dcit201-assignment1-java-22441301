// Student Name: [Wenaweme Bazinaveme]
// Student ID: [22441301]
// Question 4: Abstraction - NotificationTest
public class NotificationTest {

    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0244123456", "Your package has arrived."));
        service.add(new SmsNotification("0551234567", "A".repeat(200)));
        service.add(new EmailNotification("ama@mail.com", "Your receipt is attached."));
        service.add(new PushNotification("tok_abc12345", "You have a new message."));
        service.add(new SmsNotification("12345", "This one should fail."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        service.scheduleAll("2026-12-27 09:00");
    }
}