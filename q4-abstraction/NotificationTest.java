import java.util.Locale;

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSmsBody =
            "Reminder: Mid-semester examinations for DCIT begin on Monday at 8:00 AM. " +
            "Please bring your valid student ID card, pens, and arrive at the exam hall at least " +
            "thirty minutes before the paper starts.";

        service.add(new SmsNotification("0241234567", "Lab 3 moved to Room B2."));
        service.add(new SmsNotification("0209876543", longSmsBody));
        service.add(new EmailNotification("student@ug.edu.gh", "Syllabus update for week 7 attached."));
        service.add(new PushNotification("tok_98a7b6c5d4e3", "New grading rubric published."));
        service.add(new EmailNotification("invalid-email", "This should not be sent or scheduled."));

        System.out.println("=== Sending Notifications ===");
        double totalCost = service.sendAll();
        System.out.printf(Locale.US, "Total Cost (valid notifications): GHS %.2f%n", totalCost);

        System.out.println("\n=== Scheduling Valid Schedulable Notifications ===");
        service.scheduleAll("2026-12-28 08:00");
    }
}
