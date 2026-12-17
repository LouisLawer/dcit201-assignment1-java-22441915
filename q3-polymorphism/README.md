# Question 3: Polymorphism (Staff Payroll)

Run it:

```
javac *.java
java PayrollTest
```

## Compile-time polymorphism (method overloading)

The two `calculateBonus` methods in `Payroll`:

```java
calculateBonus(Employee e)
calculateBonus(Employee e, double percent)
```

They have the same name but different parameter lists. The compiler looks at the number and types of the arguments in each call and decides **at compile time** which version to call. `calculateBonus(staff[1])` goes to the first one, `calculateBonus(staff[1], 25)` goes to the second.

## Run-time polymorphism (method overriding)

- `calculatePay()` is overridden in `HourlyEmployee` and `CommissionEmployee`.
- `getRole()` is overridden in `HourlyEmployee`, `CommissionEmployee` and `Intern`.
- `Payroll.totalPayroll()` calls `e.calculatePay()` and `Employee.toString()` calls `getRole()` and `calculatePay()`. The compiler only knows that `e` is an `Employee`; **which version runs is decided while the program is running**, from the real type of the object.

(`describe()` is *not* polymorphism: it uses `instanceof` to test the type by hand. It is there to show pattern matching.)

## Why each employee prints the correct role even though the array is `Employee[]`

The array type `Employee[]` only says what *kind of reference* each slot holds. Each slot actually points to a real object: an `Employee`, a `HourlyEmployee`, a `CommissionEmployee` or an `Intern`, and every object remembers its true class. When Java runs `e.getRole()` it uses **dynamic dispatch**: it looks at the actual object, not the reference type, and calls the overriding version in that object's class (the JVM looks it up through the object's class method table). So the `Intern` object runs `Intern.getRole()` and prints "Intern", while the plain `Employee` runs `Employee.getRole()` and prints "Salaried".

This is also why `Employee.toString()` must call `getRole()` and `calculatePay()` instead of reading its own fields. If it used the `monthlySalary` field, an hourly worker would print 0 (the value passed to `super`) instead of the hourly pay. Calling the methods lets each subclass supply its own values, so `toString()` is written once and works for every type.

## Design notes

- `Intern` passes the 1200 stipend to `super` and overrides only `getRole()`.
- `CommissionEmployee.calculatePay()` is `super.calculatePay() + salesTotal * commissionRate`.
- `HourlyEmployee` pays the first 160 hours at the normal rate and extra hours at 1.5 times the rate.
- `describe()` uses pattern matching `instanceof HourlyEmployee h`, which tests the type and creates the variable `h` in one step (needs Java 16+).
