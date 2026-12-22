// Name: Emmanuel Boakye Sarfo
// Student ID: 22487957
// Question 1: Encapsulation (WalletTest)

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet oliver = new MoMoWallet("Oliver Twist", "0242513325", "1234");
        MoMoWallet emmanuel = new MoMoWallet("Emmanuel Blessed", "0505675423", "4321");

        System.out.println("Deposit 10000 (valid): " + oliver.deposit(10000));
        System.out.println("Deposit -50 (invalid): " + oliver.deposit(-50));
        System.out.println("Withdraw 500 with wrong PIN: " + oliver.withdraw(500, "9999"));
        System.out.println("Withdraw 1000 with right PIN: " + oliver.withdraw(1000, "1234"));
        System.out.println("Transfer 1500 to Emmanuel: " + oliver.transfer(emmanuel, 1500, "1234"));
        System.out.println("Withdraw 50000 (more than balance): " + emmanuel.withdraw(50000, "4321"));
        System.out.println("Withdraw 3000 (would break daily limit): " + oliver.withdraw(3000, "1234"));
        System.out.println("Change PIN 1234 -> 5678: " + oliver.changePin("1234", "5678"));
        System.out.println("Withdraw 100 with old PIN: " + oliver.withdraw(100, "1234"));
        System.out.println("Transfer to null: " + oliver.transfer(null, 10, "5678"));
        System.out.println("Transfer to self: " + oliver.transfer(oliver, 10, "5678"));

        try {
            new MoMoWallet("Mya Myles", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Franklyn Jackson", "0242513325", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println(oliver);
        System.out.println(emmanuel);
        System.out.println("Oliver transactions: " + oliver.getTransactionCount() + ", Emmanuel: " + emmanuel.getTransactionCount());
    }
}