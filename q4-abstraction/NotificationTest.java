// Name: Gerrard Noah | Student ID: 22445044 | Question 4
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
public class NotificationTest {
    public static void main(String[] args) {
        List<Notification> notifications = Arrays.asList(
            new SmsNotification("0241234567", "Your registration has been confirmed."),
            new EmailNotification("student@example.com", "Your examination timetable is now available."),
            new PushNotification("tok_1234567890", "You have a new notice from the university."),
            new SmsNotification("12345", "This recipient is invalid."),
            new SmsNotification("0551234567", "This is a deliberately long SMS message that is more than one hundred and sixty characters long so that the cost calculation can be tested accurately by the program.")
        );
        double total = NotificationService.sendAll(notifications);
        System.out.printf("%nTotal valid notification cost: GHS %.2f%n", total);
        System.out.println("\\nScheduling valid schedulable notifications:");
        LocalDateTime scheduledTime = LocalDateTime.of(2026, 12, 28, 9, 0);
        for (Notification n : notifications) {
            if (n instanceof Schedulable && n.isValidRecipient()) {
                ((Schedulable) n).schedule(scheduledTime);
            }
        }
    }
}
