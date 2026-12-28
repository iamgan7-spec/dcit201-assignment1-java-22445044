// Name: Gerrard Noah | Student ID: 22445044 | Question 4
public abstract class Notification {
    private final String recipient;
    private final String message;
    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }
    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }
    public abstract double calculateCost();
    public abstract boolean isValidRecipient();
    public String preview() {
        return message.length() <= 30 ? message : message.substring(0, 30) + "...";
    }
    public void send() {
        if (!isValidRecipient()) {
            System.out.println("FAILED: Invalid recipient for " + getClass().getSimpleName().replace("Notification", "").toUpperCase());
            return;
        }
        System.out.printf("%s to %s: %s | Cost: GHS %.2f%n",
            getClass().getSimpleName().replace("Notification", ""), recipient, preview(), calculateCost());
    }
}
