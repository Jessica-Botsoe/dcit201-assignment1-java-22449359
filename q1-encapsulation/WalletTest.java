public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0209876543", "4321");

        // 1. Valid and invalid deposit
        System.out.println("Valid deposit (2000): " + ama.deposit(2000.0));
        System.out.println("Invalid deposit (-50): " + ama.deposit(-50.0));

        // 2. Withdrawal with wrong PIN
        System.out.println("Withdraw wrong PIN: " + ama.withdraw(300.0, "0000"));

        // 3. Successful withdrawal
        System.out.println("Withdraw 500: " + ama.withdraw(500.0, "1234"));

        // 4. Transfer between wallets
        System.out.println("Transfer 700 to Kwame: " + ama.transfer(kwame, 700.0, "1234"));

        // 5. Withdrawal larger than balance
        System.out.println("Withdraw > balance: " + ama.withdraw(5000.0, "1234"));

        // 6. Withdrawal that breaks the daily limit (5000.0)
        ama.deposit(6000.0);
        System.out.println("Withdraw breaking daily limit (4500): " + ama.withdraw(4500.0, "1234"));

        // 7. PIN change
        System.out.println("Change PIN (valid): " + ama.changePin("1234", "9999"));
        System.out.println("Change PIN (bad old PIN): " + ama.changePin("1234", "1111"));

        // 8. Invalid phone number caught
        try {
            new MoMoWallet("Kofi Manu", "1234567890", "2222");
            System.out.println("ERROR: Invalid phone was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        // 9. Print both wallets at the end
        System.out.println("--- Final State ---");
        System.out.println(ama + " | txns=" + ama.getTransactionCount());
        System.out.println(kwame + " | txns=" + kwame.getTransactionCount());
    }
}
