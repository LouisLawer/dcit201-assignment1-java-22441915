// Name: Lawer Louis Nene Narteh
// Student ID: 22441915
// Question 4: Abstraction (Student Notification Service)

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longText = "Dear students, the end of semester exams will begin on Monday. "
                + "Please check the faculty notice board and your student portal for your "
                + "personal timetable, venue and report time. Bring your student ID card "
                + "to every paper. Good luck!";

        service.add(new SmsNotification("0241234567", "Lab moved to Room 5."));          // valid, short
        service.add(new SmsNotification("0509876543", longText));                        // valid, > 160 chars
        service.add(new SmsNotification("12345", "This one has a bad number."));         // invalid
        service.add(new EmailNotification("ama@university.edu.gh", "Your results are out."));
        service.add(new EmailNotification("not-an-email", "Invalid email address."));    // invalid
        service.add(new EmailNotification("bad.address@nodot", "Dot is before the @."));  // invalid
        service.add(new PushNotification("tok_abcdef123456", "Assignment due tomorrow."));
        service.add(new PushNotification("tok_short", "Token too short."));              // invalid

        System.out.println("Long SMS length: " + longText.length() + " characters");

        System.out.println("\n--- sendAll() ---");
        double total = service.sendAll();
        System.out.printf("%nTotal cost: GHS %.2f%n", total);

        System.out.println("\n--- scheduleAll() ---");
        service.scheduleAll("2026-12-20 08:00");
    }
}
