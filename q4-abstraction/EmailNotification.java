// Name: Lawer Louis Nene Narteh
// Student ID: 22441915
// Question 4: Abstraction (Student Notification Service)

public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    // Valid if there is an @ with a . somewhere after it.
    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null) return false;
        int at = r.indexOf('@');
        return at >= 0 && r.indexOf('.', at) > at;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}
