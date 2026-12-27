// Student Name: [Wenaweme Bazinaveme]
// Student ID: [22441301]
// Question 4: Abstraction - PushNotification
public class PushNotification extends Notification {

    public PushNotification(String recipient,String message){
        super(recipient,message);
    }



    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r.startsWith("tok_") && r.length() >= 12;
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}
