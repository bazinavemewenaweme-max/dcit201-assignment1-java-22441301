// Student Name: [Wenaweme Bazinaveme]
// Student ID: [22441301]
// Question 2: Inheritance - VehicleTest
public class VehicleTest {
    public static void main(String[] args){

        Vehicle[] vehicles = new Vehicle[]{
                new Trotro("GT-1233-6367", 30, 8, "Bolgatanga - madina"),
                new Taxi("GT-34839-3893", 10, true),
                new IntercityBus("GR-2982-8292", 40, 15.0, "STC"),
                new VipBus("GW-38238-3883", 50, 20.0, "VIP", true),
        };

        for(Vehicle v : vehicles){
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20km: GHC%.2f%n%n",v.calculateFare(20));
        }
    }
}


