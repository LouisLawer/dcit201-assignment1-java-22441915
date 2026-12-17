# Question 4: Abstraction (Student Notification Service)

Run it:

```
javac *.java
java NotificationTest
```

## Trying `new Notification(...)` in `main`

I wrote this in a test class:

```java
Notification n = new Notification("0241234567", "hello");
```

The compiler gives:

```
Bad.java:3: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "hello");
                         ^
1 error
```

**Explanation.** `Notification` is declared `abstract` and has three abstract methods (`getChannel()`, `isValidRecipient()`, `getCost()`) with no body. If Java allowed `new Notification(...)`, the object would have methods that cannot run: what channel is it, what makes its recipient valid, and what does it cost? There is no answer, because "a notification" in general does not exist, only SMS, email and push ones. So the compiler refuses to create it. You can still use `Notification` as a *type* (`List<Notification>`, `Notification n = new SmsNotification(...)`), which is exactly what `NotificationService` does.

## Why `Notification` is an abstract class and `Schedulable` is an interface

**`Notification` is an abstract class** because SMS, email and push notifications are all the same *kind of thing* (an "is-a" relationship) and share real state and code: the `recipient` and `message` fields, their getters, and the `send()` method, which does the same steps for every channel (check the recipient, cut the message to 30 characters, build the text). An abstract class can hold fields, a constructor and finished methods like `final send()`, while forcing each subclass to supply the parts that differ (channel, validation, cost). An interface cannot hold instance fields or a constructor.

**`Schedulable` is an interface** because scheduling is an *ability*, not a kind of thing (a "can-do" relationship). It has no data and no shared code, just one method. It cuts across the family: SMS and email can be scheduled but push cannot. A class can extend only **one** class in Java, but implement **many** interfaces, so using an interface lets `SmsNotification` be a `Notification` and also `Schedulable` without being forced into a different inheritance tree. It also means `scheduleAll()` can check `n instanceof Schedulable` without caring which class the notification is.

## Design notes

- `send()` is `final` so no subclass can change the message format or skip the validity check.
- The SMS cost is `ceil(length / 160) * 0.05`, written with integer arithmetic as `(length + 159) / 160`. In the test, the 230-character SMS is 2 parts, so it costs GHS 0.10.
- `sendAll()` only adds the cost of valid notifications. `scheduleAll()` skips invalid ones and skips push notifications because they are not `Schedulable`.
- Test total: 0.05 + 0.10 = **GHS 0.15**.
