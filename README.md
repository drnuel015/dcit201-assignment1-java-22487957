# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

**Full name:** Emmanuel Boakye Sarfo
**Student ID:** 22487957
**Repository link:** https://github.com/drnuel015/dcit201-assignment1-java-22487957

## How to run each question

Each question is in its own folder and compiles and runs on its own. Open a terminal, go into the folder, then compile and run:

| Question | Commands |
|---|---|
| Q1: Encapsulation | `cd q1-encapsulation` then `javac *.java` then `java WalletTest` |
| Q2: Inheritance | `cd q2-inheritance` then `javac *.java` then `java VehicleTest` |
| Q3: Polymorphism | `cd q3-polymorphism` then `javac *.java` then `java PayrollTest` |
| Q4: Abstraction | `cd q4-abstraction` then `javac *.java` then `java NotificationTest` |

## Output

### Q1: Encapsulation (MoMo Wallet)

```
Deposit 10000 (valid): true
Deposit -50 (invalid): false
Withdraw 500 with wrong PIN: false
Withdraw 1000 with right PIN: true
Transfer 1500 to Emmanuel: true
Withdraw 50000 (more than balance): false
Withdraw 3000 (would break daily limit): false
Change PIN 1234 -> 5678: true
Withdraw 100 with old PIN: false
Transfer to null: false
Transfer to self: false
Caught: Phone number must be 10 digits starting with 0.
Caught: PIN must be exactly 4 digits.
Oliver Twist (024****325): GHS 7500.00
Emmanuel Blessed (050****423): GHS 1500.00
Oliver transactions: 3, Emmanuel: 1
```

### Q2: Inheritance (Transport Fares)

```
Reg: GR-1234-24 | Capacity: 15 | Route: Legon - Circle | 20km Fare: GHS 19.00
Reg: GW-4410-25 | Capacity: 4 | A/C: Yes | 20km Fare: GHS 42.00
Reg: GT-8821-24 | Capacity: 45 | Company: STC | 20km Fare: GHS 50.00
Reg: VR-9001-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes | 20km Fare: GHS 97.50
```

### Q3: Polymorphism (Staff Payroll)

```
=== Staff ===
ID: S001 | Name: Oliver Twist | Role: Salaried | Pay: GHS 4500.00
ID: H001 | Name: Emmanuel Blessed | Role: Hourly | Pay: GHS 3800.00
ID: C001 | Name: Mya Myles | Role: Commission | Pay: GHS 3500.00
ID: I001 | Name: Franklyn Jackson | Role: Intern | Pay: GHS 1200.00

=== Hourly pay checks ===
ID: H002 | Name: Beyonce Hills | Role: Hourly | Pay: GHS 2400.00
ID: H003 | Name: Bush Washington | Role: Hourly | Pay: GHS 3200.00

=== Total Payroll ===
GHS 13000.00

=== Bonus for Oliver Twist ===
Default (10%): GHS 450.00
15%: GHS 675.00

=== Describe ===
Oliver Twist is on a fixed amount.
Emmanuel Blessed worked 180.0 hours.
Mya Myles sold GHS 30000.00 worth of goods.
Franklyn Jackson is on a fixed amount.
```

### Q4: Abstraction (Student Notification Service)

```
Long SMS length: 199 characters

=== Sending all ===
[SMS] To: 0242513325 | Message: Dear Oliver Twist, your lab gr... | Cost: GHS 0.05
[SMS] To: 0505675423 | Message: Dear students, please note tha... | Cost: GHS 0.10
FAILED [SMS]: invalid recipient '12345'
[Email] To: oliver.twist@st.ug.edu.gh | Message: Your results are ready. | Cost: GHS 0.00
FAILED [Email]: invalid recipient 'mya.myles.gmail.com'
[Push] To: tok_franklyn_jackson_01 | Message: New assignment uploaded to Sak... | Cost: GHS 0.00
FAILED [Push]: invalid recipient 'tok_123'

Total cost of valid notifications: GHS 0.15

=== Scheduling all ===
SMS to 0242513325 scheduled for 2026-12-23 09:00
SMS to 0505675423 scheduled for 2026-12-23 09:00
Email to oliver.twist@st.ug.edu.gh scheduled for 2026-12-23 09:00
```

## Answers to the "In your README" parts

### Q1: Why there is no `setBalance()` and no `getPin()`

The balance should only change through `deposit()`, `withdraw()` and `transfer()`, because each of these checks the rules first (the amount must be above zero, the PIN must be right, there must be enough money, and the daily limit must not be passed). A `setBalance()` method would let any code set any balance and skip all those checks.

There is no `getPin()` because the PIN is a secret. If the class gave it out, any other code could read it, print it or use it. The PIN is only compared inside the class, in `withdraw()` and `changePin()`.

If `balance` were `public`, any code could write `wallet.balance = 1000000;` and create money from nothing, with no PIN, no daily limit and no transaction counted. It could also set a negative balance. The numbers in `withdrawnToday` and `transactionCount` would then be wrong too, and it would be very hard to find which part of the program broke the wallet.

### Q2: Class hierarchy and the `final` method error

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

I tried to override `getRegistrationNumber()` in `Taxi`. The compiler gave this error:

```
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

In `Vehicle`, the method `getRegistrationNumber()` is declared `final`. A `final` method cannot be overridden by any subclass, so the compiler refuses. This is done on purpose, because the registration number identifies the vehicle and no vehicle type should be able to change how it is read. I removed the test code afterwards, so it is not in the repository.

### Q3: Compile-time and run-time polymorphism

**Compile-time polymorphism (method overloading):** the two `calculateBonus` methods in `Payroll`, `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. They have the same name and different parameters, and the compiler decides which one to use from the arguments in the call.

**Run-time polymorphism (method overriding):** `calculatePay()` and `getRole()` are overridden in `HourlyEmployee`, `CommissionEmployee` and `Intern` (the intern overrides only `getRole()`). When these are called on an `Employee` variable, Java chooses the version to run while the program is running. `toString()` in `Employee` and the loops in `PayrollTest` and `totalPayroll()` use this.

**Why each employee prints the correct role even though the array type is `Employee[]`:** the array type only says what kind of reference each slot holds. When a method is called, Java looks at the real object in that slot, not the type of the array. A `HourlyEmployee` object in the array therefore runs `HourlyEmployee`'s `getRole()` and returns "Hourly", an `Intern` returns "Intern", and so on.

### Q4: Instantiating an abstract class, and abstract class versus interface

I tried to write `new Notification(...)` in `main`. The compiler gave this error:

```
NotificationTest.java:9: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0242513325", "Hello");   // EXPERIMENT
                         ^
1 error
```

`Notification` is an abstract class, and abstract classes cannot be created with `new`, because they have methods that are not finished (`getChannel()`, `isValidRecipient()` and `getCost()` have no body). Only a subclass that fills them in, such as `SmsNotification`, can be created. I removed the test line afterwards, so it is not in the repository.

**Why `Notification` is an abstract class:** all notifications share data (the recipient and the message) and shared code (`send()`), and each kind fills in its own details (channel, validity rules and cost). An abstract class lets the shared parts be written once and forces every subclass to supply the rest.

**Why `Schedulable` is an interface:** scheduling is an ability that only some notifications have, not a kind of notification. SMS and email can be scheduled, but push cannot. A class can extend only one parent class but can implement many interfaces, so an interface lets any class add this ability without being forced into the `Notification` family. The `NotificationService` then uses `instanceof Schedulable` to schedule only the notifications that can be.

## Use of AI tools

I used AI tools (Claude by Anthropic and Gemini) to assist with this assignment for concept explanations, code review, and drafting reference Java classes and test programs so I could follow along and explain every part in the lab. I created the public GitHub repository, compiled and ran all programs locally, performed the compiler-error experiments for Q2 and Q4 myself, and managed the Git commits and pushes myself.