// Student Name: [Wenaweme Bazinaveme]
// Student ID: [22441301]
// Question 3: Polymorphism - PayrollTest

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Ama Serwaa", "S001", 4000),
                new HourlyEmployee("Kofi Mensah", "S002", 25, 180),
                new CommissionEmployee("Efua Owusu", "S003", 2500, 20000, 0.05),
                new Intern("Yaw Boateng", "S004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal payroll: GHS%.2f%n", Payroll.totalPayroll(staff));

        System.out.printf("Bonus for %s (10%%): GHS%.2f%n",
                staff[2].getName(), Payroll.calculateBonus(staff[2]));
        System.out.printf("Bonus for %s (15%%): GHSs%.2f%n%n",
                staff[2].getName(), Payroll.calculateBonus(staff[2], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}