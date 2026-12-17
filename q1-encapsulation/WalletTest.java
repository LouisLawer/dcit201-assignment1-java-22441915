// Name: Lawer Louis Nene Narteh
// Student ID: 22441915
// Question 1: Encapsulation (Mobile Money Wallet)

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0509876543", "4321");

        System.out.println("--- Deposits ---");
        System.out.println("Deposit 3000 into Ama (valid): " + ama.deposit(3000));
        System.out.println("Deposit -50 into Ama (invalid): " + ama.deposit(-50));
        System.out.println("Deposit 0 into Ama (invalid): " + ama.deposit(0));

        System.out.println("\n--- Withdrawals ---");
        System.out.println("Withdraw 100 with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 200 with correct PIN: " + ama.withdraw(200, "1234"));
        System.out.println("Balance now: " + ama.getBalance());

        System.out.println("\n--- Transfer ---");
        System.out.println("Transfer 500 Ama -> Kofi: " + ama.transfer(kofi, 500, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
        System.out.println("Transfer to self: " + ama.transfer(ama, 10, "1234"));
        System.out.println("Ama: " + ama);
        System.out.println("Kofi: " + kofi);

        System.out.println("\n--- Withdraw more than balance ---");
        System.out.println("Withdraw 99999 from Ama: " + ama.withdraw(99999, "1234"));

        System.out.println("\n--- Daily limit ---");
        ama.deposit(10000);
        // Ama has withdrawn 200 + 500 (transfer) = 700 so far today.
        System.out.println("Withdraw 4000 (700 + 4000 = 4700, within limit): " + ama.withdraw(4000, "1234"));
        System.out.println("Withdraw 400 (4700 + 400 = 5100, breaks limit): " + ama.withdraw(400, "1234"));
        System.out.println("Withdraw 300 (4700 + 300 = 5000, exactly the limit): " + ama.withdraw(300, "1234"));
        System.out.println("Withdraw 1 more (over limit): " + ama.withdraw(1, "1234"));

        System.out.println("\n--- PIN change ---");
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("9999", "5555"));
        System.out.println("Change PIN to 'abc' (not 4 digits): " + ama.changePin("1234", "abc"));
        System.out.println("Change PIN 1234 -> 5555: " + ama.changePin("1234", "5555"));
        System.out.println("Withdraw 1 with OLD PIN: " + ama.withdraw(1, "1234"));

        System.out.println("\n--- Invalid wallet creation ---");
        try {
            new MoMoWallet("Bad Phone", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad Phone 2", "1241234567", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad Pin", "0241234567", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("\n--- Final state ---");
        System.out.println(ama);
        System.out.println(kofi);
        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kofi transactions: " + kofi.getTransactionCount());
    }
}
