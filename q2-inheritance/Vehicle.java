// Student Name: [Wenaweme Bazinaveme]
// Student ID: [22441301]
// Question 2: Inheritance - Vehicle

public class Vehicle {
    private final String  registrationNumber;
    private final  int capacity;
    protected double baseFare;
    public static final double RATE_PER_KM = 1.50;


    public Vehicle(String  registrationNumber,int capacity,double baseFare){
     this.registrationNumber = registrationNumber;
     this.capacity = capacity;
     this.baseFare = baseFare;
    }

    // the method public final String getRegistrationNumber(), and getCapacity().
    public final String getRegistrationNumber(){
        return registrationNumber;
    }
    public int getCapacity(){
        return capacity;
    }

    //the Vehicle, calculateFare(double km) returns baseFare + RATE_PER_KM * km
    public double calculateFare(double km){
        return baseFare + RATE_PER_KM *km;
    }
    //getDetails() returns the registration number and capacity, for example Reg: GR-1234-24 | Capacity: 15.
    public String getDetails(){
        return "Reg: " + getRegistrationNumber() + " | " + "Capacity: " + getCapacity();
    }


}
