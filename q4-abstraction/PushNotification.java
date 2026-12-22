// Name: Emmanuel Boakye Sarfo
// Student ID: 22487957
// Question 4: Abstraction (PushNotification)

public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    // Valid device token: starts with tok_ and is at least 12 characters long
    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.startsWith("tok_") && r.length() >= 12;
    }

    // Push notifications are free
    @Override
    public double getCost() {
        return 0.0;
    }
}