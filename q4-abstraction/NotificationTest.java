// Name: Emmanuel Boakye Sarfo
// Student ID: 22487957
// Question 4: Abstraction (NotificationTest)

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMessage = "Dear students, please note that the DCIT 201 lab test has been moved to Thursday at "
                + "8am in the main computer lab. Bring your student ID and your laptop, and arrive early so that "
                + "we can start on time.";

        service.add(new SmsNotification("0242513325", "Dear Oliver Twist, your lab group has been posted."));
        service.add(new SmsNotification("0505675423", longMessage));
        service.add(new SmsNotification("12345", "This SMS has an invalid number."));
        service.add(new EmailNotification("oliver.twist@st.ug.edu.gh", "Your results are ready."));
        service.add(new EmailNotification("mya.myles.gmail.com", "This email has no @ sign."));
        service.add(new PushNotification("tok_franklyn_jackson_01", "New assignment uploaded to Sakai."));
        service.add(new PushNotification("tok_123", "This token is too short."));

        System.out.println("Long SMS length: " + longMessage.length() + " characters");

        System.out.println("\n=== Sending all ===");
        double total = service.sendAll();
        System.out.println("\nTotal cost of valid notifications: GHS " + String.format("%.2f", total));

        System.out.println("\n=== Scheduling all ===");
        service.scheduleAll("2026-12-23 09:00");
    }
}