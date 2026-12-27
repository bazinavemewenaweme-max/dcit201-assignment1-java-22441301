// Student Name: [Wenaweme Bazinaveme]
// Student ID: [22441301]
// Question 3: Polymorphism - Employee
public class Employee {
    private  String name;
    private  String staffId;
    private  double monthlySalary;


    public Employee(String name,String staffId,double monthlySalary){
        this.name = name;
        this.staffId =staffId;
        this.monthlySalary = monthlySalary;
    }

    // the getters
    public String getName(){
        return name;
    }
    public String getStaffId(){
        return staffId;
    }

    // the methods
    public double calculatePay(){
        return monthlySalary;
    }
    public String getRole(){
        return "Salaried";
    }

    @Override
    public String toString() {
        return staffId + " | " + name + " | " + getRole() + " | Pay: GHC" + String.format("%.2f", calculatePay());
    }


}
