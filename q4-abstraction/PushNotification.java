// Name: Gerrard Noah | Student ID: 22445044 | Question 4
public class PushNotification extends Notification {
    public PushNotification(String recipient, String message) { super(recipient, message); }
    @Override public boolean isValidRecipient() { return getRecipient() != null && getRecipient().matches("[A-Za-z0-9_]{8,}"); }
    @Override public double calculateCost() { return 0.0; }
}
