// Name: Gerrard Noah | Student ID: 22445044 | Question 4
import java.time.LocalDateTime;
public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) { super(recipient, message); }
    @Override public boolean isValidRecipient() {
        if (getRecipient() == null) return false;
        int at = getRecipient().indexOf('@');
        return at > 0 && at == getRecipient().lastIndexOf('@')
            && getRecipient().indexOf('.', at) > at + 1
            && getRecipient().indexOf('.', at) < getRecipient().length() - 1;
    }
    @Override public double calculateCost() { return 0.0; }
    @Override public void schedule(LocalDateTime dateTime) {
        System.out.println("Email scheduled for " + dateTime + " to " + getRecipient());
    }
}
