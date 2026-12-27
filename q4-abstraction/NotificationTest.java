// Name: Agyemang Rendolf | Student ID: 22480966 | Question: 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0241234567", "The lab starts at 9am tomorrow."));
        service.add(new EmailNotification("ama@example.com", "Your timetable is ready."));
        service.add(new PushNotification("tok_1234567890", "A new notice is available."));
        service.add(new SmsNotification("1234567890", "This recipient is invalid."));
        service.add(new SmsNotification("0201234567", "x".repeat(161)));

        double totalCost = service.sendAll();
        System.out.printf("Total valid notification cost: GHS %.2f%n", totalCost);
        System.out.println("Scheduled notifications:");
        service.scheduleAll("2026-12-28 09:00");
    }
}