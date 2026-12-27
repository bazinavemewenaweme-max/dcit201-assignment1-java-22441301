// Student Name: [Wenaweme Bazinaveme]
// Student ID: [22441301]
// Question 4: Abstraction - Notification

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    // the getters
    public String getRecipient(){
        return recipient;
    }
    public  String getMessage(){
        return message;
    }

    //the abstract methods String getChannel(), boolean isValidRecipient() and double getCost().
    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();


    public final String send() {
        if (!isValidRecipient()) {
            return "Failed: invalid recipient " + getRecipient();
        }

        String message = getMessage();
        if (message .length() > 30) {
            message = message.substring(0, 30) + "...";
        }

        return "Channel: " + getChannel()
                + " | Recipient: " + getRecipient()
                + " | Message: " + message
                + " | Cost: GHS" + String.format("%.2f", getCost());
    }



}
