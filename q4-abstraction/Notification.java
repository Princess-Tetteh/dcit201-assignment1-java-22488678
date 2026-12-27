/*
 * Name: Princess Akua Tetteh
 * Student ID: 22488678
 * Question: 4 - Abstraction
 */

public abstract class Notification {

    private String recipient;
    private String message;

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

    public final String send() {

        if (!isValidRecipient()) {
            return "FAILED: Invalid recipient for " + getChannel();
        }

        String shortMessage = message;

        if (message.length() > 30) {
            shortMessage = message.substring(0, 30) + "...";
        }

        return "SENT via " + getChannel()
            + " to " + recipient
            + " | Message: " + shortMessage
            + " | Cost: GHS " + String.format("%.2f", getCost());
    }
}