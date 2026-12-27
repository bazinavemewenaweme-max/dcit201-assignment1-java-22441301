// Student Name: [Wenaweme Bazinaveme]
// Student ID: [22441301]
// Question 2: Inheritance - VipBus
public class VipBus extends IntercityBus{
    private boolean hasWifi;

    public VipBus(String  registrationNumber,int capacity,double baseFare,String company,boolean hasWifi){
        super(registrationNumber,capacity,baseFare,company);
        this.hasWifi = hasWifi;
    }


    //fair
    @Override
    public double calculateFare(double km){
        return super.calculateFare(km)* 1.5;
    }

    @Override
    public String getDetails(){
        return super.getDetails() + " | " + "Wifi Status: " + (hasWifi? "has wifi": "No wifi");
    }
}
