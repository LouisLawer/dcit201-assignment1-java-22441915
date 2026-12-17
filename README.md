# OOP Assignment: Encapsulation, Inheritance, Polymorphism, Abstraction

**Name:** Lawer Louis Nene Narteh
**Student ID:** 22441915
**Public repository:** https://github.com/LouisLawer/dcit201-assignment1-java-22441915

## Structure

| Folder | Principle | Test program |
|---|---|---|
| `q1-encapsulation` | Encapsulation (Mobile Money Wallet) | `WalletTest` |
| `q2-inheritance` | Inheritance (Transport Fares) | `VehicleTest` |
| `q3-polymorphism` | Polymorphism (Staff Payroll) | `PayrollTest` |
| `q4-abstraction` | Abstraction (Student Notification Service) | `NotificationTest` |

## How to run each question

Java 16 or newer is needed (Question 3 uses pattern matching with `instanceof`). There are no `package` statements, so each folder compiles and runs on its own.

```
cd q1-encapsulation
javac *.java
java WalletTest

cd ../q2-inheritance
javac *.java
java VehicleTest

cd ../q3-polymorphism
javac *.java
java PayrollTest

cd ../q4-abstraction
javac *.java
java NotificationTest
```

---

## Question 1: Encapsulation (Mobile Money Wallet)

### Output of `java WalletTest`

```
--- Deposits ---
Deposit 3000 into Ama (valid): true
Deposit -50 into Ama (invalid): false
Deposit 0 into Ama (invalid): false

--- Withdrawals ---
Withdraw 100 with wrong PIN: false
Withdraw 200 with correct PIN: true
Balance now: 2800.0

--- Transfer ---
Transfer 500 Ama -> Kofi: true
Transfer to null: false
Transfer to self: false
Ama: Ama Mensah (024****567): GHS 2300.00
Kofi: Kofi Boateng (050****543): GHS 500.00

--- Withdraw more than balance ---
Withdraw 99999 from Ama: false

--- Daily limit ---
Withdraw 4000 (700 + 4000 = 4700, within limit): true
Withdraw 400 (4700 + 400 = 5100, breaks limit): false
Withdraw 300 (4700 + 300 = 5000, exactly the limit): true
Withdraw 1 more (over limit): false

--- PIN change ---
Change PIN with wrong old PIN: false
Change PIN to 'abc' (not 4 digits): false
Change PIN 1234 -> 5555: true
Withdraw 1 with OLD PIN: false

--- Invalid wallet creation ---
Caught: Phone number must be 10 digits starting with 0
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits

--- Final state ---
Ama Mensah (024****567): GHS 8000.00
Kofi Boateng (050****543): GHS 500.00
Ama transactions: 6
Kofi transactions: 1
```

### Why the class has no `setBalance()` and no `getPin()`, and what could go wrong if `balance` were public

**No `setBalance()`.** A setter would let any code put any number into the balance, skipping every rule the wallet is supposed to enforce: the PIN check, the "amount must be above 0" check, the "cannot withdraw more than the balance" check, the daily limit and the transaction count. The balance should change only as a result of a valid deposit, withdrawal or transfer, so only those methods touch it.

**No `getPin()`.** The PIN is a secret. If the class could hand it out, any other class (or any bug) could read it and use it to withdraw money. The PIN stays private, and the class only offers *checking* methods: `withdraw`, `transfer` and `changePin` compare an attempt with the real PIN internally. Outside code can prove it knows the PIN but can never read it.

**If `balance` were public**, any class could write `wallet.balance = 1000000;` and create money from nothing, or `wallet.balance = 0;` and wipe out someone's savings. Nothing would check a PIN, the daily limit would be bypassed, and `transactionCount` would no longer match the real history. A slip such as `balance -= amount` in unrelated code could silently make the balance negative. Because the field would be readable and writable everywhere, a bug could come from anywhere in the program and would be very hard to track down. With `balance` private, the rules are enforced in one small place (the wallet's own methods), so the wallet is always in a valid state.

---

## Question 2: Inheritance (Transport Fares)

### Output of `java VehicleTest`

```
Fares for a 20.0 km trip
--------------------------------
Reg: GR-0001-24 | Capacity: 10
   Fare: GHS 35.00
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina
   Fare: GHS 18.00
Reg: GW-5678-23 | Capacity: 4 | A/C: Yes
   Fare: GHS 48.00
Reg: GW-5679-23 | Capacity: 4 | A/C: No
   Fare: GHS 40.00
Reg: AS-4321-22 | Capacity: 60 | Company: OA Travel
   Fare: GHS 50.00
Reg: AS-8765-25 | Capacity: 40 | Company: VIP Jeoun | Wi-Fi: Yes
   Fare: GHS 75.00
```

### Class hierarchy

```
Vehicle
├── Trotro          (adds route; fare = baseFare + 0.80 * km)
├── Taxi            (capacity fixed at 4; fare = Vehicle fare, +20% if A/C)
└── IntercityBus    (adds company; uses Vehicle's calculateFare())
    └── VipBus      (adds Wi-Fi; fare = 1.5 * IntercityBus fare)
```

### Trying to override `getRegistrationNumber()` in `Taxi`

I added this method to `Taxi` (in a scratch copy, then removed it):

```java
@Override
public String getRegistrationNumber() {
    return "TAXI-" + super.getRegistrationNumber();
}
```

The compiler error:

```
Taxi.java:19: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

**Explanation.** In `Vehicle` the method is declared `public final String getRegistrationNumber()`. The keyword `final` on a method means no subclass may replace it. The registration number identifies a vehicle, so every type of vehicle must report it in exactly the same way; a subclass that changed it could make a taxi pretend to be another vehicle. The compiler enforces this rule, so the code does not compile.

---

## Question 3: Polymorphism (Staff Payroll)

### Output of `java PayrollTest`

```
--- Staff ---
[S001] Esi Owusu | Salaried | GHS 3500.00
[H001] Yaw Asante | Hourly | GHS 2850.00
[C001] Akua Darko | Commission | GHS 4000.00
[I001] Kwame Nkrumah Jr | Intern | GHS 1200.00

--- Total payroll ---
GHS 11550.00

--- Bonus for Yaw Asante ---
Default 10%: GHS 285.00
Custom 25%:  GHS 712.50

--- describe() ---
Esi Owusu is on a fixed amount
Yaw Asante worked 180.0 hours
Akua Darko sold GHS 40000.00
Kwame Nkrumah Jr is on a fixed amount
```

### Compile-time polymorphism

Method **overloading**: the two `calculateBonus` methods in `Payroll`, `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. They share a name but have different parameter lists, so the compiler chooses which one to call from the number and types of the arguments, **at compile time**.

### Run-time polymorphism

Method **overriding**: `calculatePay()` is overridden in `HourlyEmployee` and `CommissionEmployee`, and `getRole()` is overridden in `HourlyEmployee`, `CommissionEmployee` and `Intern`. `Payroll.totalPayroll()` calls `e.calculatePay()` and `Employee.toString()` calls `getRole()` and `calculatePay()`. The compiler only knows that `e` is an `Employee`; which version runs is decided **while the program is running**, from the real type of the object.

(`describe()` uses `instanceof` to test the type by hand, so it shows pattern matching rather than polymorphism.)

### Why each employee prints the correct role even though the array type is `Employee[]`

The array type `Employee[]` only says what kind of reference each slot holds. Each slot points to a real object (an `Employee`, `HourlyEmployee`, `CommissionEmployee` or `Intern`), and every object remembers its true class. When Java runs `e.getRole()` it uses **dynamic dispatch**: it looks at the actual object, not the reference type, and calls the overriding version from that object's class. So the `Intern` object runs `Intern.getRole()` and prints "Intern", while the plain `Employee` runs `Employee.getRole()` and prints "Salaried".

This is also why `Employee.toString()` calls `getRole()` and `calculatePay()` instead of reading its own fields: an hourly worker's `monthlySalary` field is 0, so reading it would print the wrong pay. Calling the methods lets each subclass supply its own values.

---

## Question 4: Abstraction (Student Notification Service)

### Output of `java NotificationTest`

```
Long SMS length: 230 characters

--- sendAll() ---
SMS to 0241234567: "Lab moved to Room 5." (cost GHS 0.05)
SMS to 0509876543: "Dear students, the end of seme..." (cost GHS 0.10)
FAILED: invalid recipient '12345' for SMS
Email to ama@university.edu.gh: "Your results are out." (cost GHS 0.00)
FAILED: invalid recipient 'not-an-email' for Email
FAILED: invalid recipient 'bad.address@nodot' for Email
Push to tok_abcdef123456: "Assignment due tomorrow." (cost GHS 0.00)
FAILED: invalid recipient 'tok_short' for Push

Total cost: GHS 0.15

--- scheduleAll() ---
SMS to 0241234567 scheduled for 2026-12-20 08:00
SMS to 0509876543 scheduled for 2026-12-20 08:00
Email to ama@university.edu.gh scheduled for 2026-12-20 08:00
```

### Trying `new Notification(...)` in `main`

```java
Notification n = new Notification("0241234567", "hello");
```

The compiler error:

```
Bad.java:3: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "hello");
                         ^
1 error
```

**Explanation.** `Notification` is `abstract` and has three abstract methods (`getChannel()`, `isValidRecipient()`, `getCost()`) with no body. If Java allowed `new Notification(...)`, the object would have methods that cannot run: what channel is it, what makes its recipient valid, and what does it cost? "A notification" in general does not exist, only SMS, email and push ones, so the compiler refuses to create it. `Notification` can still be used as a *type* (`List<Notification>`, `Notification n = new SmsNotification(...)`), which is what `NotificationService` does.

### Why `Notification` is an abstract class and `Schedulable` is an interface

**`Notification` is an abstract class** because SMS, email and push notifications are all the same *kind of thing* (an "is-a" relationship) and share real state and code: the `recipient` and `message` fields, their getters, and the `send()` method, which does the same steps for every channel. An abstract class can hold fields, a constructor and finished methods like `final send()`, while forcing each subclass to supply the parts that differ. An interface cannot hold instance fields or a constructor.

**`Schedulable` is an interface** because scheduling is an *ability* (a "can-do" relationship), not a kind of thing. It has no data and no shared code, only one method, and it cuts across the family: SMS and email can be scheduled but push cannot. A class can extend only one class but can implement many interfaces, so `SmsNotification` can be a `Notification` and also `Schedulable`. It also lets `scheduleAll()` check `n instanceof Schedulable` without caring which class the notification is.
