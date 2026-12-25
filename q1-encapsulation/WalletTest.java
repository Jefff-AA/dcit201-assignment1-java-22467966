/*
Name: Jephthah Akunnor Annor
Student ID: 22467966
Question: 1 - Encapsulation
*/
public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet wallet1 =
            new MoMoWallet("Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 =
            new MoMoWallet("Kojo Mensah", "0557654321", "5678");

        System.out.println("===== WALLET TESTING =====");

        // 1. Valid deposit
        System.out.println("\n1. Valid deposit:");
        System.out.println(wallet1.deposit(7000));

        // 2. Invalid deposit
        System.out.println("\n2. Invalid deposit:");
        System.out.println(wallet1.deposit(0));

        // 3. Withdrawal with wrong PIN
        System.out.println("\n3. Wrong PIN withdrawal:");
        System.out.println(wallet1.withdraw(500, "9999"));

        // 4. Successful withdrawal
        System.out.println("\n4. Successful withdrawal:");
        System.out.println(wallet1.withdraw(1000, "1234"));

        // 5. Deposit into second wallet
        System.out.println("\n5. Deposit into second wallet:");
        System.out.println(wallet2.deposit(500));

        // 6. Transfer between wallets
        System.out.println("\n6. Transfer:");
        System.out.println(wallet1.transfer(wallet2, 500, "1234"));

        // 7. Withdrawal larger than balance
        System.out.println("\n7. Withdrawal above balance:");
        System.out.println(wallet1.withdraw(10000, "1234"));

        // 8. Withdrawal that breaks daily limit
        System.out.println("\n8. Withdrawal above daily limit:");
        System.out.println(wallet1.withdraw(4000, "1234"));

        // 9. Change PIN
        System.out.println("\n9. Change PIN:");
        System.out.println(wallet1.changePin("1234", "4321"));

        // 10. Invalid phone number
        System.out.println("\n10. Invalid phone number:");

        try {
            MoMoWallet invalidWallet =
                new MoMoWallet("Kofi", "1234567890", "1234");

        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // Print both wallets
        System.out.println("\n===== FINAL WALLET DETAILS =====");

        System.out.println(wallet1);
        System.out.println(wallet2);

        // Print transaction counts
        System.out.println("\nTransaction counts:");
        System.out.println("Wallet 1: "
                + wallet1.getTransactionCount());

        System.out.println("Wallet 2: "
                + wallet2.getTransactionCount());
    }
}
