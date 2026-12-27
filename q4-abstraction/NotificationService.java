// Student Name: [Wenaweme Bazinaveme]
// Student ID: [22441301]
// Question 4: Abstraction - NotificationService
import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications = new ArrayList<>();

    public void add(Notification n) {
        notifications.add(n);
    }

    public double sendAll() {
        double total = 0.0;
        for (Notification n : notifications) {
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                total += n.getCost();
            }
        }
        return total;
    }

    public void scheduleAll(String dateTime) {
        for (Notification n : notifications) {
            if (n.isValidRecipient() && n instanceof Schedulable) {
                System.out.println(((Schedulable) n).schedule(dateTime));
            }
        }
    }
}
