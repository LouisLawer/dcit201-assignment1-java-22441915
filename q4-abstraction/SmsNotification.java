// Name: Lawer Louis Nene Narteh
// Student ID: 22441915
// Question 4: Abstraction (Student Notification Service)

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.matches("0\\d{9}");
    }

    // GHS 0.05 for every 160 characters or part of 160.
    @Override
    public double getCost() {
        int length = getMessage().length();
        int parts = (length + 159) / 160;   // rounds up
        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
