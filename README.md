# DCIT 201 Assignment 1: Java OOP Principles

**Name:** Agyemang Rendolf  
**Student ID:** 22480966  
**Public repository:** https://github.com/Rendolf-22480966/dcit201-assignment1-java-22480966

## How to run

Open a terminal in the folder for a question, compile its Java files, then run its test class:

    cd q1-encapsulation
    javac *.java
    java WalletTest

For Q2, use q2-inheritance and VehicleTest. For Q3, use q3-polymorphism and PayrollTest. For Q4, use q4-abstraction and NotificationTest. Each question has no package declaration and runs independently.

## Question 1: Encapsulation

There is no setBalance() because a public setter could let callers bypass the wallet's deposit, withdrawal, balance, and daily-limit checks. There is no getPin() because returning the PIN would expose an authentication secret. If balance were public, outside code could change it directly, create or remove money, and make the transaction count and daily limit unreliable.

### WalletTest output

    Valid deposit: true
Invalid deposit: false
Withdrawal with wrong PIN: false
Successful withdrawal: true
Transfer to Kwame: true
Withdrawal above balance: false
Withdrawal above daily limit: false
PIN change: true
Withdrawal with new PIN: true
Invalid phone caught: Phone number must be 10 digits starting with 0.
Final wallets:
Ama Mensah (024****567): GHS 2950.00
Kwame Owusu (020****543): GHS 2000.00

## Question 2: Inheritance

Class hierarchy:

    Vehicle
    ├── Trotro
    ├── Taxi
    └── IntercityBus
        └── VipBus

getRegistrationNumber() is final in Vehicle, so a subclass cannot override it. Attempting to override it in Taxi produces this compiler error:

    <temporary folder>\BadTaxi.java:2: error: constructor Taxi in class Taxi cannot be applied to given types;
class BadTaxi extends Taxi {
^
  required: String,double,boolean
  found:    no arguments
  reason: actual and formal argument lists differ in length
<temporary folder>\BadTaxi.java:4: error: getRegistrationNumber() in BadTaxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
2 errors

### VehicleTest output

    Reg: GR-1000-24 | Capacity: 20
20 km fare: GHS 130.00
Reg: GR-2000-24 | Capacity: 15 | Route: Madina - Circle
20 km fare: GHS 21.00
Reg: GR-3000-24 | Capacity: 4 | A/C: Yes
20 km fare: GHS 96.00
Reg: GR-4000-24 | Capacity: 45 | Company: Coastal Express
20 km fare: GHS 180.00
Reg: GR-5000-24 | Capacity: 30 | Company: VIP Transit | Wi-Fi: Yes
20 km fare: GHS 345.00

## Question 3: Polymorphism

Compile-time polymorphism is shown by the overloaded calculateBonus methods: the compiler chooses a method from its parameter list. Run-time polymorphism is shown when subclasses override calculatePay() and getRole(). Employee.toString() calls those methods, so Java dispatches to the object's actual subclass implementation even when the reference is stored in an Employee[].

### PayrollTest output

    ST-001 | Ama Mensah | Salaried | Pay: GHS 4000.00
ST-002 | Kojo Asare | Hourly | Pay: GHS 4375.00
ST-003 | Esi Boateng | Commission | Pay: GHS 3500.00
IN-004 | Yaw Owusu | Intern | Pay: GHS 1200.00
Total payroll: GHS 13075.00
Default bonus for Esi: GHS 350.00
15% bonus for Esi: GHS 525.00
Ama Mensah is on a fixed monthly salary.
Kojo Asare worked 170.0 hours.
Esi Boateng sold GHS 10000.00 worth of goods.
Yaw Owusu is on a fixed stipend of GHS 1,200.00.

## Question 4: Abstraction

Notification is an abstract class because it holds shared recipient and message data and supplies the common send() process, while leaving channel-specific validation, name, and cost to subclasses. It cannot be instantiated directly because it has abstract methods. Schedulable is an interface because it describes an optional capability that SMS and email notifications provide; push notifications do not implement it.

### NotificationTest output

    SMS to 0241234567: "The lab starts at 9am tomorrow..." | Cost: GHS 0.05
Email to ama@example.com: "Your timetable is ready." | Cost: GHS 0.00
Push to tok_1234567890: "A new notice is available." | Cost: GHS 0.00
FAILED: Invalid SMS recipient: 1234567890
SMS to 0201234567: "xxxxxxxxxxxxxxxxxxxxxxxxxxxxxx..." | Cost: GHS 0.10
Total valid notification cost: GHS 0.15
Scheduled notifications:
SMS to 0241234567 scheduled for 2026-12-28 09:00
Email to ama@example.com scheduled for 2026-12-28 09:00
SMS to 0201234567 scheduled for 2026-12-28 09:00

## AI use

I used ChatGPT to generate and explain parts of the code and to help prepare this README. I proceeded based on the lecturer's verbal class guidance that AI use was permitted.