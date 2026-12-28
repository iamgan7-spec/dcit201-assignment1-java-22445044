// Name: Gerrard Noah | Student ID: 22445044 | Question 4
import java.util.List;
public class NotificationService {
    public static double sendAll(List<Notification> notifications) {
        double total = 0;
        for (Notification notification : notifications) {
            if (notification.isValidRecipient()) {
                notification.send();
                total += notification.calculateCost();
            } else {
                notification.send();
            }
        }
        return total;
    }
}
