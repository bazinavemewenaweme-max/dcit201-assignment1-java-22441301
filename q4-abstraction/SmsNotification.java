// Student Name: [Wenaweme Bazinaveme]
// Student ID: [22441301]
// Question 4: Abstraction - SmsNotification

public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient,String message){
        super(recipient, message);
    }

    @Override
    public boolean isValidRecipient(){
        return getRecipient().matches("0\\d{9}");
    }

    @Override
    public String getChannel(){
        return "SMS";
    }

    @Override
    public double getCost(){
        int parts = (getMessage().length() + 159)/160;
        return parts *0.05;
    }

    @Override
    public String schedule(String dateTime){
        return "the SMS is scheduled to arrive at " + dateTime + " to " + getRecipient();
    }
    
}
