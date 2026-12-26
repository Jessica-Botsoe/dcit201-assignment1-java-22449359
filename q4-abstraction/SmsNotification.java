public class SmsNotification extends Notification implements Schedulable {
    private static final int SEGMENT_LENGTH = 160;
    private static final double COST_PER_SEGMENT = 0.05;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String recipient = getRecipient();
        return recipient != null && recipient.matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        String message = getMessage();
        int length = (message == null) ? 0 : message.length();
        int segments = (length == 0) ? 1 : (int) Math.ceil((double) length / SEGMENT_LENGTH);
        return segments * COST_PER_SEGMENT;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format(
            "[SMS] Scheduled for %s to %s.",
            dateTime,
            getRecipient()
        );
    }
}
