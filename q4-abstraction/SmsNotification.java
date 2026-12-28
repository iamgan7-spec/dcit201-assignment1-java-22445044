// Name: Gerrard Noah | Student ID: 22445044 | Question 4
import java.time.LocalDateTime;
public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) { super(recipient, message); }
    @Override public boolean isValidRecipient() { return getRecipient() != null && getRecipient().matches("0\\d{9}"); }
    @Override public double calculateCost() { return Math.ceil(getMessage().length() / 160.0) * 0.05; }
    @Override public void schedule(LocalDateTime dateTime) {
        System.out.println("SMS scheduled for " + dateTime + " to " + getRecipient());
    }
}
