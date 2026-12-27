public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "A".repeat(200) + " - Exam timetable is now published on Sakai.";

        service.add(new SmsNotification("0241112233", "Registration closes Friday."));
        service.add(new SmsNotification("0559998877", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Welcome to DCIT 201!"));
        service.add(new PushNotification("tok_device_998877", "New lecture slides uploaded."));
        service.add(new EmailNotification("invalid-email", "Should fail validation."));

        double totalCost = service.sendAll();
        System.out.printf("Total Cost (valid notifications): GHS %.2f%n", totalCost);

        System.out.println("--- Scheduling ---");
        service.scheduleAll("2026-12-28 08:00");
    }
}