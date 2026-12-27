public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0209876543", "4321");

        // 1. Valid and invalid deposit
        System.out.println("Valid deposit (6000): " + ama.deposit(6000.0));
        System.out.println("Invalid deposit (-50): " + ama.deposit(-50.0));

        // 2. Withdrawal with wrong PIN
        System.out.println("Withdraw wrong PIN (200): " + ama.withdraw(200.0, "0000"));

        // 3. Successful withdrawal
        System.out.println("Withdraw valid (500): " + ama.withdraw(500.0, "1234"));

        // 4. Transfer between wallets (counts toward daily limit)
        System.out.println("Transfer Ama -> Kwame (300): " + ama.transfer(kwame, 300.0, "1234"));
        System.out.println("Self-transfer rejected: " + ama.transfer(ama, 50.0, "1234"));
        System.out.println("Null-transfer rejected: " + ama.transfer(null, 50.0, "1234"));

        // 5. Withdrawal larger than balance
        System.out.println("Withdraw > balance (99999): " + ama.withdraw(99999.0, "1234"));

        // 6. Withdrawal that breaks daily limit (500 + 300 = 800 used; 4300 would reach 5100)
        System.out.println("Withdraw > daily limit (4300): " + ama.withdraw(4300.0, "1234"));

        // 7. PIN change
        System.out.println("Change PIN (wrong old): " + ama.changePin("9999", "5678"));
        System.out.println("Change PIN (invalid new): " + ama.changePin("1234", "12"));
        System.out.println("Change PIN (valid): " + ama.changePin("1234", "5678"));

        // 8. Invalid phone number caught
        try {
            new MoMoWallet("Kofi", "1234567890", "1111");
        } catch (IllegalArgumentException ex) {
            System.out.println("Caught invalid phone: " + ex.getMessage());
        }

        // 9. Print both wallets at the end
        System.out.println(ama + " | txns=" + ama.getTransactionCount());
        System.out.println(kwame + " | txns=" + kwame.getTransactionCount());
    }
}