// Name: Emmanuel Boakye Sarfo
// Student ID: 22487957
// Question 4: Abstraction (Notification)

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

    // Each type of notification decides these for itself
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // Same for every channel, so it is final and cannot be overridden
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED [" + getChannel() + "]: invalid recipient '" + recipient + "'";
        }
        String shortMessage = message;
        if (message.length() > 30) {
            shortMessage = message.substring(0, 30) + "...";
        }
        return "[" + getChannel() + "] To: " + recipient + " | Message: " + shortMessage
                + " | Cost: GHS " + String.format("%.2f", getCost());
    }
}