
public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "EMAIL";
    }

    @Override
    public boolean isValidRecipient() {
        if (getRecipient() == null) {
            return false;
        }
        int at = getRecipient().indexOf('@');
        if (at < 0) {
            return false;
        }
        return getRecipient().indexOf('.', at + 1) > at + 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("Email to %s scheduled for %s", getRecipient(), dateTime);
    }
}