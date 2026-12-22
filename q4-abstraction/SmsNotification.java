// Name: Emmanuel Boakye Sarfo
// Student ID: 22487957
// Question 4: Abstraction (SmsNotification)

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    // Valid phone number: 10 digits starting with 0
    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.matches("0\\d{9}");
    }

    // GHS 0.05 for every 160 characters or part of 160
    @Override
    public double getCost() {
        int parts = (getMessage().length() + 159) / 160;
        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}