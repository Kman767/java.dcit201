public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        // 1. Standard SMS (<= 160 chars -> GHS 0.05)
        service.add(new SmsNotification("0241234567", "Reminder: DCIT201 lecture starts at 8:00 AM tomorrow."));

        // 2. Long SMS (> 160 chars -> 2 segments -> GHS 0.10)
        String longSms = "URGENT FACULTY NOTICE: All Level 200 Computer Science students must complete their online course registration and submit their signed practical forms at the department office before Friday at 4:00 PM.";
        service.add(new SmsNotification("0559876543", longSms));

        // 3. Valid Email (Free, Schedulable)
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your mid-semester exam timetable has been published on Sakai."));

        // 4. Valid Push Notification (Free, NOT Schedulable)
        service.add(new PushNotification("tok_ug_app_998877", "New assignment posted in DCIT201!"));

        // 5. Invalid Recipients (Should fail send() and be skipped in scheduleAll() & total cost)
        service.add(new SmsNotification("12345", "Invalid phone SMS"));
        service.add(new EmailNotification("invalid-email.com", "Invalid email address"));
        service.add(new PushNotification("bad_token", "Invalid push token"));

        System.out.println("=== SENDING ALL NOTIFICATIONS ===");
        double totalCost = service.sendAll();
        System.out.printf("%nTotal Cost of Valid Notifications: GHS %.2f%n", totalCost);

        System.out.println("\n=== SCHEDULING VALID SCHEDULABLE NOTIFICATIONS ===");
        service.scheduleAll("2026-12-28 08:00 AM");
    }
}

