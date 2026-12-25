
# DCIT 201 - Assignment 1
## Object-Oriented Programming Principles in Java

### Student Information
- Name: Jephthah Akunnor Annor
- Student ID: 22467966
- GitHub Repository: https://github.com/Jefff-AA/dcit-assignment1-java-22467966.git

## Question 1: Encapsulation 

- How to Run;

Open the q1-encapsulation folder in the terminal.

Compile:
javac *.java

Run:
java WalletTest

### Program Output
===== WALLET TESTING =====

1. Valid deposit:
true

2. Invalid deposit:
false

3. Wrong PIN withdrawal:
false

4. Successful withdrawal:
true

5. Deposit into second wallet:
true

6. Transfer:
true

7. Withdrawal above balance:
false

8. Withdrawal above daily limit:
false

9. Change PIN:
true

10. Invalid phone number: <br>
Caught: Phone number must be 10 digits starting with 0.

===== FINAL WALLET DETAILS ===== <br>
Ama Mensah (024****567): GHS 5500.00 <br>
Kojo Mensah (055****321): GHS 1000.00

Transaction counts: <br>
Wallet 1: 3 <br>
Wallet 2: 2

### Explanation
The class has no setBalance() because allowing
direct balance changes could bypass the wallet's
validation rules.

It has no getPin() because exposing the PIN
would create a security risk.

If balance were public, outside code could
change it without following the deposit and
withdrawal rules.

### Question 2: Inheritance 

- How to Run; 

Open the q2-inheritance folder in the terminal.

Compile:
javac *.java

Run:
java VehicleTest

### Program Output
===== TRANSPORT FARE REPORT ===== 

Vehicle Details: <br>
Reg: GR-1234-24 | Capacity: 15 | Route: Madina to Accra <br>
Fare for 20.0 km: GHS 21.00

Vehicle Details: <br>
Reg: GR-5678-24 | Capacity: 4 | A/C: Yes <br>
Fare for 20.0 km: GHS 48.00

Vehicle Details:
Reg: GR-9012-24 | Capacity: 45 | Company: STC <br>
Fare for 20.0 km: GHS 50.00

Vehicle Details:
Reg: GR-3456-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes <br>
Fare for 20.0 km: GHS 90.00

### Explanation
The class hierarchy:

Vehicle <br>
  | <br>
  |---- Trotro <br>
  | <br>
  |---- Taxi <br>
  | <br>
  |---- IntercityBus <br>
  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;| <br>
  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;|---- VipBus

The "Vehicle" class is the parent class. "Trotro", "Taxi" and "IntercityBus" inherit from it. "VipBus" inherits from "IntercityBus".

This structure allows the subclasses to reuse common properties and methods from their parent classes.

In Java, a final method cannot be overridden by any subclass. Therefore, when I tried to override it in the "Taxi" class, the compiler produced an error.

*Compiler error:*
Taxi.java:43: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
              ^
  overridden method is final
1 error

The error occurs because the "final" keyword prevents subclasses from changing the implementation of the method.
This ensures that all vehicle subclasses use the original "getRegistrationNumber()" method defined in the "Vehicle" class.

### Question 3: Polymorphism 

- How to Run; 

Open the q3-polymorphism folder in the terminal.

Compile:
javac *.java

Run:
java PayrollTest

### Program Output
===== STAFF PAYROLL ===== <br>
Staff ID: ST001, Name: Ama Mensah, Role: Salaried, Pay: GHS 3000.00 <br>
Staff ID: ST002, Name: Kojo Mensah, Role: Hourly, Pay: GHS 3500.00 <br>
Staff ID: ST003, Name: Abena Owusu, Role: Commission, Pay: GHS 2500.00 <br>
Staff ID: ST004, Name: Kwame Asare, Role: Intern, Pay: GHS 1200.00 

Total Payroll: GHS 10200.00

===== BONUS CALCULATIONS ===== <br>
10% Bonus for Ama Mensah: GHS 300.00 <br>
20% Bonus for Ama Mensah: GHS 600.00

===== EMPLOYEE DESCRIPTIONS ===== <br>
Ama Mensah receives a fixed monthly salary of GHS 3000.00. <br>
Kojo Mensah worked 170.0 hours. <br>
Abena Owusu sold GHS 10000.00 worth of products. <br>
Kwame Asare receives a fixed amount of GHS 1200.00.

### Explanation
Compile-time polymorphism is demonstrated through the two overloaded "calculateBonus()" methods in the "Payroll" class. One method calculates a 10% bonus, while the other accepts a percentage as an argument. Java determines which method to use based on the arguments supplied.

Run-time polymorphism is demonstrated through method overriding in "Employee", "HourlyEmployee", "CommissionEmployee", and "Intern". The subclasses provide their own implementations of methods such as "calculatePay()" and "getRole()".

*Why each employee displays the correct role*; <br>
Although the employees are stored in an "Employee[]" array, Java uses the actual object type when calling overridden methods. Therefore, each employee displays the correct role and calculates its own pay. This is an example of run-time polymorphism.

## Question 4: Abstraction

- How to Run; 

Open the q4-abstraction folder in the terminal.

Compile:
javac *.java

Run:
java NotificationTest

### Program Output
===== SENDING NOTIFICATIONS ===== <br>
Channel: SMS, Recipient: 0241234567, Message: Your examination results are r..., Cost: GHS 0.05 <br>
Channel: Email, Recipient: student@gmail.com, Message: Your assignment has been recei..., Cost: GHS 0.00 <br>
Channel: Push Notification, Recipient: tok_1234567890, Message: You have a new notification., Cost: GHS 0.00 <br>
Failed: Invalid recipient for SMS <br>
Channel: SMS, Recipient: 0201234567, Message: This is a long SMS message. Th..., Cost: GHS 0.15

Total Notification Cost: GHS 0.20

===== SCHEDULING NOTIFICATIONS ===== <br>
SMS scheduled for 2026-12-26 10:00 AM <br>
Email scheduled for 2026-12-26 10:00 AM <br>
SMS scheduled for 2026-12-26 10:00 AM <br>

**Compiler error:**

NotificationTest.java:68: error: Notification is abstract; cannot be instantiated
    Notification test = new Notification(
                        ^
1 error

**Explanation:**
The error occurs because "Notification" is an abstract class. Abstract classes cannot be instantiated directly. Objects must be created from concrete subclasses such as "SmsNotification", "EmailNotification" or "PushNotification".

"Notification" is an abstract class because it contains shared data and common methods that all notification types need. It also declares abstract methods that its subclasses must implement.

"Schedulable" is an interface because it defines a behaviour that different notification classes can implement without requiring them to share a parent class specifically for scheduling. This allows SMS and Email notifications to support scheduling, while Push notifications do not.

## AI Usage Statementt

I used ChatGPT to understand Java concepts, troubleshoot errors,and receive guidance while developing and testing my assignment. I reviewed and tested the code and worked to understand how it works.