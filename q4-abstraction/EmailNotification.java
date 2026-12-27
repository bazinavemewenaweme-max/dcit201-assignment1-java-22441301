// Student Name: [Wenaweme Bazinaveme]
// Student ID: [22441301]
// Question 4: Abstraction - EmailNotification
public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient,String message){
        super(recipient,message);
    }

    @Override
    public boolean isValidRecipient(){
        String r = getRecipient();
        int atSign = r.indexOf("@");
        return atSign > 0 && r.indexOf('.',atSign) > atSign + 1;
    }

    @Override
    public String getChannel(){
        return "Email";
    }

    @Override
    public double getCost(){
        return 0.0;
    }

    @Override
    public String schedule(String dateTime){
        return "the email is scheduled to arrive at " + dateTime + " to " + getRecipient();
    }
    
}
