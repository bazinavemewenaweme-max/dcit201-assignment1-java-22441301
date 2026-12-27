// Student Name: [Wenaweme Bazinaveme]
// Student ID: [22441301]
// Question 2: Inheritance - Trotro
public class Trotro extends Vehicle {
    private String route;


    public Trotro(String  registrationNumber,int capacity,double baseFare,String route){
        super(registrationNumber,capacity,baseFare);
        this.route = route;
    }

    // the fair for the trotro is baseFare + 0.80 * km
    @Override
    public double calculateFare(double km) {
        return baseFare + 0.80 * km;
    }
    // the addding of route to the result of super.getDetails().
    @Override
    public String getDetails(){
        return super.getDetails() + " | " + "Route: " + route;
    }


}

