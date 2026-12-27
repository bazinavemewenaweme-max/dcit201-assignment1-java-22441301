# Object-Oriented Programming Assignment
 
**Name:** Wenaweme Bazinaveme  
**Student ID:** 22441301  
**Public repository:** https://github.com/bazinavemewenaweme-max/dcit201-assignment1-java-22441301.git
 
## How to run
 
You need JDK 16 or later. From the top folder of the repository:
 
| Question | Commands |
|---|---|
| 1. Encapsulation | `cd Q1` then `javac *.java` then `java WalletTest` |
| 2. Inheritance | `cd Q2` then `javac *.java` then `java VehicleTest` |
| 3. Polymorphism | `cd Q3` then `javac *.java` then `java PayrollTest` |
| 4. Abstraction | `cd Q4` then `javac *.java` then `java NotificationTest` |
 
Run `cd ..` to return to the top folder before the next question.
 
## Question 1: Mobile Money Wallet
 
### Output
 
```text
===== MOBILE MONEY WALLET TEST =====
 
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Successful transfer: true
Withdrawal exceeding balance: false
Withdrawal exceeding daily limit: false
PIN changed successfully: true
Withdrawal using new PIN: true
Invalid phone number caught: Phone number must be 10 digits starting with 0.
 
===== FINAL WALLET DETAILS =====
Wenaweme Bazinaveme (024****567): GHS 6500.00
Nana Frimpomaa (055****543): GHS 1000.00
 
Wallet 1 transactions: 4
Wallet 2 transactions: 1
```
 
### Why is there no setBalance() and no getPin()?
 
A `setBalance()` method would let any code put any amount into a wallet without following the rules. The balance should only change through `deposit()`, `withdraw()` and `transfer()`, which check the amount. Withdrawals and transfers also check the PIN and the daily limit.
 
A `getPin()` method would let other code read the PIN and then use it to withdraw or transfer money. The class never needs to give the PIN out: it only compares the PIN that is entered with the one it stores.
 
If `balance` were public, any class could write `wallet.balance = 1000000;` or `wallet.balance = -50;`. This would create money from nothing or leave a negative balance, and it would bypass the PIN, the daily limit and the transaction count.
 
## Question 2: Transport Fares
 
### Output
 
```text
Reg: GT-1233-6367 | Capacity: 30 | Route: Bolgatanga - madina
Fare for 20km: GHC24.00
 
Reg: GT-34839-3893 | Capacity: 4 | A/C: Yes
Fare for 20km: GHC48.00
 
Reg: GR-2982-8292 | Capacity: 40 | Company: STC
Fare for 20km: GHC45.00
 
Reg: GW-38238-3883 | Capacity: 50 | Company: VIP | Wifi Status: has wifi
Fare for 20km: GHC75.00
```
 
### Class hierarchy
 
```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```
 
### Overriding getRegistrationNumber() in Taxi
 
I added this method to `Taxi`:
 
```java
@Override
public String getRegistrationNumber() { return "X"; }
```
 
Compiler error:
 
```text
Taxi.java:14: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
1 error
```
 
`getRegistrationNumber()` is declared `final` in `Vehicle`, so no subclass can override it. This guarantees that every vehicle reports the registration number stored by `Vehicle`. I removed the method afterwards.
 
## Question 3: Staff Payroll
 
### Output
 
```text
S001 | Ama Serwaa | Salaried | Pay: GHC4000.00
S002 | Kofi Mensah | Hourly | Pay: GHC4750.00
S003 | Efua Owusu | Commission | Pay: GHC3500.00
S004 | Yaw Boateng | Intern | Pay: GHC1200.00
 
Total payroll: GHC13450.00
Bonus for Efua Owusu (10%): GHC350.00
Bonus for Efua Owusu (15%): GHC525.00
 
Ama Serwaa is on a fixed amount
Kofi Mensah worked 180.0 hours
Efua Owusu sold GHC20000.00
Yaw Boateng is on a fixed amount
```
 
### Compile-time and run-time polymorphism
 
**Compile-time polymorphism (overloading):** `Payroll` has two methods named `calculateBonus`, one taking `(Employee e)` and one taking `(Employee e, double percent)`. The compiler chooses between them from the arguments in the call.
 
**Run-time polymorphism (overriding):** `HourlyEmployee` and `CommissionEmployee` override `calculatePay()` and `getRole()`, and `Intern` overrides `getRole()`. The calls to these methods in `toString()`, `totalPayroll()` and `calculateBonus()` run the version that belongs to the actual object.
 
### Why does each employee print the correct role?
 
The array type `Employee[]` only controls which methods the compiler allows us to call. Each element still refers to an object of its own class. When `getRole()` is called, Java looks at the actual object at run time and runs that class's version (dynamic method dispatch). `toString()` calls `getRole()` instead of using a fixed value, so an `Intern` prints "Intern" and an `HourlyEmployee` prints "Hourly".
 
## Question 4: Notification Service
 
### Output
 
```text
Channel: SMS | Recipient: 0244123456 | Message: Your package has arrived. | Cost: GHC0.05
Channel: SMS | Recipient: 0551234567 | Message: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... | Cost: GHC0.10
Channel: Email | Recipient: ama@mail.com | Message: Your receipt is attached. | Cost: GHC0.00
Channel: Push | Recipient: tok_abc12345 | Message: You have a new message. | Cost: GHC0.00
Failed: invalid recipient 12345
Total cost: GHS 0.15
the SMS is scheduled to arrive at 2026-12-27 09:00 to 0244123456
the SMS is scheduled to arrive at 2026-12-27 09:00 to 0551234567
the email is scheduled to arrive at 2026-12-27 09:00 to ama@mail.com
```
 
### Trying new Notification(...)
 
I added this line to `main`:
 
```java
Notification n = new Notification("0244123456", "Hello");
```
 
Compiler error:
 
```text
NotificationTest.java:8: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0244123456", "Hello");
                         ^
1 error
```
 
`Notification` is abstract, so it cannot be instantiated. It has no code for `getChannel()`, `isValidRecipient()` or `getCost()`, so an object of it would be incomplete. We create a subclass such as `SmsNotification` instead. I removed the line afterwards.
 
### Why an abstract class and an interface?
 
`Notification` is an abstract class because every channel shares the same fields, constructor, getters and `send()` method. An abstract class can hold this shared code and still leave the channel-specific methods to the subclasses.
 
`Schedulable` is an interface because it describes an ability that only some notifications have. SMS and email can be scheduled, but push cannot. A class can extend only one class but can implement several interfaces.
 
## AI use statement
 
I used Claude (an AI assistant by Anthropic). It checked my code against the requirements and pointed out fixes. It also drafted how my README should look like, including how i should write answers and the compiler error experiments in the README.


