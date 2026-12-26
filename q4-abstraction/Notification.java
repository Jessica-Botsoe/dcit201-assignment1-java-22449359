import java.util.Locale;

public abstract class Notification {
    private final String recipient;
    private final String message;

    protected Notification(String recipient, String message) {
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

    public final String send() {
        if (!isValidRecipient()) {
            return String.format(
                "[%s] Failed to send to '%s': invalid recipient.",
                getChannel(),
                recipient
            );
        }

        String preview = formatPreview(message);
        return String.format(
            Locale.US,
            "[%s] Sent to %s | \"%s\" | Cost: GHS %.2f",
            getChannel(),
            recipient,
            preview,
            getCost()
        );
    }

    private static String formatPreview(String text) {
        if (text == null) {
            return "";
        }
        if (text.length() <= 30) {
            return text;
        }
        return text.substring(0, 30) + "...";
    }
}
