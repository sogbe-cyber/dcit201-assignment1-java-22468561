// Name: Sogbe Christopher | ID: 22468561 | Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Class starts at 8am"));
        service.add(new SmsNotification("0551234567", "Exam reminder. ".repeat(12)));
        service.add(new EmailNotification("ama@ug.edu.gh", "Results are out"));
        service.add(new PushNotification("tok_abc12345", "New notice"));
        service.add(new SmsNotification("12345", "Bad number"));

        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));
        service.scheduleAll("2027-01-10 09:00");
    }
}