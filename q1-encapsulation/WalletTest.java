// Student Name: [Wenaweme Bazinaveme]
// Student ID: [22441301]
// Question 1: Encapsulation - MOMOWALLET
public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet wallet1 = new MoMoWallet("Wenaweme Bazinaveme", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Nana Frimpomaa", "0559876543", "5678");

        System.out.println("===== MOBILE MONEY WALLET TEST =====");

        // 1. Valid deposit
        System.out.println("\nValid deposit: " + wallet1.deposit(10000));

        // 2. Invalid deposit
        System.out.println("Invalid deposit: " + wallet1.deposit(-500));

        // 3. Withdrawal with wrong PIN
        System.out.println("Wrong PIN withdrawal: " + wallet1.withdraw(500, "9999"));

        // 4. Successful withdrawal
        System.out.println("Successful withdrawal: " + wallet1.withdraw(2000, "1234"));

        // 5. Successful transfer
        System.out.println("Successful transfer: " + wallet1.transfer(wallet2, 1000, "1234"));

        // 6. Withdrawal larger than balance
        System.out.println("Withdrawal exceeding balance: " + wallet1.withdraw(10000, "1234"));

        // 7. Withdrawal exceeding daily limit
        System.out.println("Withdrawal exceeding daily limit: " + wallet1.withdraw(2500, "1234"));

        // 8. Change PIN
        System.out.println("PIN changed successfully: " + wallet1.changePin("1234", "4321"));

        // Test withdrawal with new PIN
        System.out.println("Withdrawal using new PIN: " + wallet1.withdraw(500, "4321"));


        try {
            MoMoWallet wallet3 = new MoMoWallet("John Mensah", "1234567890", "1234");

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: " + e.getMessage());
        }


        System.out.println("\n===== FINAL WALLET DETAILS =====");

        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("\nWallet 1 transactions: "
                + wallet1.getTransactionCount());

        System.out.println("Wallet 2 transactions: "
                + wallet2.getTransactionCount());
    }
}
