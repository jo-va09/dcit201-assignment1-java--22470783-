public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet wallet1 =
            new MoMoWallet("Nana Kwame", "0241234573", "1234");

        MoMoWallet wallet2 =
            new MoMoWallet("Kingsley BASOAH", "0559876571", "5678");

        // 1. Valid deposit
        System.out.println("Valid deposit: "
            + wallet1.deposit(4000));

        // 2. Invalid deposit
        System.out.println("Invalid deposit: "
            + wallet1.deposit(-500));

        // 3. Withdrawal with wrong PIN
        System.out.println("Wrong PIN withdrawal: "
            + wallet1.withdraw(500, "9999"));

        // 4. Successful withdrawal
        System.out.println("Successful withdrawal: "
            + wallet1.withdraw(1000, "1234"));

        // 5. Transfer between wallets
        System.out.println("Successful transfer: "
            + wallet1.transfer(wallet2, 1500, "1234"));

        // 6. Withdrawal larger than balance
        System.out.println("Withdrawal above balance: "
            + wallet1.withdraw(5000, "1234"));

        // 7. Withdrawal that breaks daily limit
        System.out.println("Top-up deposit: "
            + wallet1.deposit(3000));

        // 8. Change PIN
        System.out.println("PIN changed: "
            + wallet1.changePin("1234", "4321"));

        // 9. Test new PIN
        System.out.println("Withdrawal using new PIN: "
            + wallet1.withdraw(500, "4321"));

        // 10. Invalid phone number
        try {
            MoMoWallet wallet3 =
                new MoMoWallet("Mary Opoku", "123456", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: "
                + e.getMessage());
        }

        // Print both wallets
        System.out.println("\nFinal Wallet Details:");
        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}
