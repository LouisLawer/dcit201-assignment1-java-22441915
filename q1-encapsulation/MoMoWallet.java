// Name: Lawer Louis Nene Narteh
// Student ID: 22441915
// Question 1: Encapsulation (Mobile Money Wallet)

public class MoMoWallet {

    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0");
        }
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;
    }

    private boolean pinMatches(String attempt) {
        return attempt != null && pin.equals(attempt);
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    // Core withdrawal logic. Does not count the transaction, so that
    // transfer() can reuse it and still count only one transaction.
    private boolean doWithdraw(double amount, String pin) {
        if (!pinMatches(pin)) return false;
        if (amount <= 0) return false;
        if (amount > balance) return false;
        if (withdrawnToday + amount > DAILY_LIMIT) return false;
        balance -= amount;
        withdrawnToday += amount;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (doWithdraw(amount, pin)) {
            transactionCount++;
            return true;
        }
        return false;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }
        if (!doWithdraw(amount, pin)) {
            return false;
        }
        if (!to.deposit(amount)) {
            // Cannot normally happen (amount > 0 was already checked); undo to be safe.
            balance += amount;
            withdrawnToday -= amount;
            return false;
        }
        transactionCount++;
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pinMatches(oldPin)) return false;
        if (newPin == null || !newPin.matches("\\d{4}")) return false;
        this.pin = newPin;
        return true;
    }

    public String getOwnerName() { return ownerName; }
    public String getPhoneNumber() { return phoneNumber; }
    public double getBalance() { return balance; }
    public int getTransactionCount() { return transactionCount; }

    // 0241234567 -> 024****567
    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}
