# Question 2: Inheritance (Transport Fares)

Run it:

```
javac *.java
java VehicleTest
```

## Class hierarchy

```
Vehicle
├── Trotro          (adds route; fare = baseFare + 0.80 * km)
├── Taxi            (capacity fixed at 4; fare = Vehicle fare, +20% if A/C)
└── IntercityBus    (adds company; uses Vehicle's calculateFare())
    └── VipBus      (adds Wi-Fi; fare = 1.5 * IntercityBus fare)
```

## Trying to override `getRegistrationNumber()` in Taxi

I added this method to `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI-" + super.getRegistrationNumber();
}
```

The compiler gives:

```
Taxi.java:19: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

**Explanation.** In `Vehicle` the method is declared `public final String getRegistrationNumber()`. The keyword `final` on a method means "no subclass may replace this method". The registration number identifies a vehicle, so every type of vehicle must report it in exactly the same way; a subclass that changed it could make a taxi pretend to be a different vehicle. The compiler enforces this rule, so the code does not compile. (I removed the override again; the submitted `Taxi.java` does not contain it.)

## Design notes

- `registrationNumber` and `capacity` are `private final` in `Vehicle`. Subclasses read them only through `getRegistrationNumber()`, `getCapacity()` and `super.getDetails()`.
- `baseFare` is `protected`, so subclasses (`Trotro`) can use it directly.
- Every subclass constructor starts with `super(...)`. `Taxi` passes the fixed capacity `4`.
- `IntercityBus` does not override `calculateFare()`, so it inherits `Vehicle`'s. `VipBus` then calls `super.calculateFare(km)`, which resolves to that inherited version, and multiplies by 1.5.
- Every overriding method has `@Override`.
