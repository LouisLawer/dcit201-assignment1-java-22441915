# Question 1: Encapsulation (Mobile Money Wallet)

Run it:

```
javac *.java
java WalletTest
```

## Why there is no `setBalance()` and no `getPin()`

**No `setBalance()`.** A setter would let any code put any number into the balance, skipping every rule the wallet is supposed to enforce: the PIN check, the "amount must be above 0" check, the "cannot withdraw more than the balance" check, the daily limit, and the transaction count. The balance should only ever change as a result of a valid deposit, withdrawal or transfer, so those are the only methods that touch it.

**No `getPin()`.** The PIN is a secret. If the class could hand it out, any other class (or any bug, or any person reading the code that calls it) could read it and use it to withdraw money. Instead the PIN stays private and the class offers only *checking* methods (`withdraw`, `transfer`, `changePin` compare an attempt with the real PIN internally). Outside code can prove it knows the PIN, but can never read it.

## What could go wrong if `balance` were public

If `balance` were a public field, any class could write `wallet.balance = 1000000;` and create money from nothing, or `wallet.balance = 0;` and wipe out someone's savings. Nothing would check a PIN, the daily limit would be bypassed, and `transactionCount` would no longer match the real history. A simple typo such as `balance -= amount` in unrelated code could silently make the balance negative. Because the field would be readable and writable everywhere, a bug could come from anywhere in the program and would be very hard to track down. With `balance` private, there is one small place (the wallet's own methods) where the rules are enforced, so the wallet can always be trusted to be in a valid state.

## Design notes

- `phoneNumber` is `final`: it is set once in the constructor and never changes.
- The constructor throws `IllegalArgumentException` for a bad phone number or PIN, so an invalid wallet can never exist.
- `transfer()` uses a private helper `doWithdraw()` (the same checks as `withdraw()`) and the receiver's `deposit()`. This way the transfer counts the daily limit but the sender is only charged **one** transaction for it, not two.
- A transfer to `null` or to the same wallet is rejected.
