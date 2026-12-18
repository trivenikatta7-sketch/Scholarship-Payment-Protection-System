package ScholarshipPaymentSystem;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    public String sendNotification(
            int studentId, String message) {

        System.out.println("========== NOTIFICATION ==========");
        System.out.println("Student ID: " + studentId);
        System.out.println("Message: " + message);
        System.out.println("==================================");

        return "Notification sent successfully";
    }
}
