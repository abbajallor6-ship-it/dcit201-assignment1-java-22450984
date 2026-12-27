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
        return getRecipient() != null && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int len = getMessage() == null ? 0 : getMessage().length();
        int parts = Math.max(1, (int) Math.ceil(len / 160.0));
        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("SMS to %s scheduled for %s", getRecipient(), dateTime);
    }
}