public class WalletTest {
    public static void main(String[] args) {
        System.out.println("=== 1 & 2. CONSTRUCTOR & VALIDATION TESTS ===");
        System.out.println("Daily Limit Constant: GHS " + MoMoWallet.DAILY_LIMIT);

        try {
            new MoMoWallet("Kofi", "02412345", "1234");
            System.out.println("FAIL: Accepted short phone number");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS (Expected Fail): Rejected short phone -> " + e.getMessage());
        }

        try {
            new MoMoWallet("Kofi", "1241234567", "1234");
            System.out.println("FAIL: Accepted phone not starting with 0");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS (Expected Fail): Rejected phone not starting with 0 -> " + e.getMessage());
        }

        try {
            new MoMoWallet("Kofi", "0241234567", "12");
            System.out.println("FAIL: Accepted 2-digit PIN");
        } catch (IllegalArgumentException e) {
            System.out.println("PASS (Expected Fail): Rejected non-4-digit PIN -> " + e.getMessage());
        }

        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0559876543", "4321");
        System.out.println("PASS: Created Ama's wallet, initial balance = " + ama.getBalance());

        System.out.println("\n=== 3. DEPOSIT TESTS ===");
        System.out.println("Deposit 0 (expect false): " + ama.deposit(0));
        System.out.println("Deposit -100 (expect false): " + ama.deposit(-100));
        System.out.println("Deposit 6000 (expect true): " + ama.deposit(6000));
        System.out.println("Balance after valid deposit (expect 6000.0): " + ama.getBalance());

        System.out.println("\n=== 4. WITHDRAW TESTS ===");
        System.out.println("Withdraw wrong PIN (expect false): " + ama.withdraw(500, "9999"));
        System.out.println("Withdraw 0 (expect false): " + ama.withdraw(0, "1234"));
        System.out.println("Withdraw -50 (expect false): " + ama.withdraw(-50, "1234"));
        System.out.println("Withdraw more than balance 7000 (expect false): " + ama.withdraw(7000, "1234"));
        System.out.println("Withdraw valid 4000 (expect true): " + ama.withdraw(4000, "1234"));
        System.out.println("Withdraw 1500 exceeding 5000 daily limit (expect false): " + ama.withdraw(1500, "1234"));

        System.out.println("\n=== 5. TRANSFER TESTS ===");
        System.out.println("Transfer to null wallet (expect false): " + ama.transfer(null, 200, "1234"));
        System.out.println("Transfer to same wallet (expect false): " + ama.transfer(ama, 200, "1234"));
        System.out.println("Transfer 1200 exceeding remaining 1000 daily limit (expect false): " + ama.transfer(kwame, 1200, "1234"));
        System.out.println("Transfer valid 800 to Kwame (expect true): " + ama.transfer(kwame, 800, "1234"));
        System.out.println("Ama balance (expect 1200.0): " + ama.getBalance());
        System.out.println("Kwame balance (expect 800.0): " + kwame.getBalance());

        System.out.println("\n=== 6. CHANGE PIN TESTS ===");
        System.out.println("Change PIN with wrong old PIN (expect false): " + ama.changePin("0000", "5678"));
        System.out.println("Change PIN to invalid 3-digit PIN (expect false): " + ama.changePin("1234", "567"));
        System.out.println("Change PIN valid 1234 -> 5678 (expect true): " + ama.changePin("1234", "5678"));
        System.out.println("Withdraw 100 with old PIN 1234 (expect false): " + ama.withdraw(100, "1234"));
        System.out.println("Withdraw 100 with new PIN 5678 (expect true): " + ama.withdraw(100, "5678"));

        System.out.println("\n=== 7, 8 & 9. TRANSACTION COUNT, GETTERS & TOSTRING ===");
        System.out.println("Ama transaction count (expect 4): " + ama.getTransactionCount());
        System.out.println("Kwame transaction count (expect 1): " + kwame.getTransactionCount());
        System.out.println("Owner Name: " + ama.getOwnerName());
        System.out.println("Full Phone: " + ama.getPhoneNumber());
        System.out.println("Masked Phone: " + ama.getMaskedPhone());
        System.out.println("toString output: " + ama);
        
    System.out.println("Ama wallet: " + ama);
System.out.println("Kwame wallet: " + kwame);
    }
}
