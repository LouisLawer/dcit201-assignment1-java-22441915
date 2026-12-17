// Name: Lawer Louis Nene Narteh
// Student ID: 22441915
// Question 4: Abstraction (Student Notification Service)

public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // Template method: the steps are fixed here, the details come from subclasses.
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: invalid recipient '" + recipient + "' for " + getChannel();
        }
        String preview = message.length() > 30 ? message.substring(0, 30) + "..." : message;
        return String.format("%s to %s: \"%s\" (cost GHS %.2f)",
                getChannel(), recipient, preview, getCost());
    }
}
