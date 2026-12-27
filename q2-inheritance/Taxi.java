// Student Name: [Wenaweme Bazinaveme]
// Student ID: [22441301]
// Question 2: Inheritance - Taxi
public class Taxi extends Vehicle {
    private boolean airConditioned;


    public Taxi(String reg, double baseFare, boolean airConditioned){
        super(reg, 4,baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double taxiFare = super.calculateFare(km);
        if(airConditioned){
            return (taxiFare) * 1.2;
        }
        return taxiFare;
    }


    @Override
    public String getDetails(){
        return super.getDetails() +" | " +"A/C: " + (airConditioned? "Yes": "No");
    }
}
