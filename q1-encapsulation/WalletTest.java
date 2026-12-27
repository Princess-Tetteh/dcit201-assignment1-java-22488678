
/*
 * Name: Princess Akua Tetteh
 * Student ID: 22488678
 * Question: 1 - Encapsulation
 */

public class WalletTest {

    public static void main(String[] args) {

        MoMoWallet wallet1 =
                new MoMoWallet("Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 =
                new MoMoWallet("Kojo Asante", "0201234567", "5678");

        System.out.println("VALID DEPOSIT: "
                + wallet1.deposit(4000));

        System.out.println("INVALID DEPOSIT: "
                + wallet1.deposit(-100));

        System.out.println("WRONG PIN WITHDRAWAL: "
                + wallet1.withdraw(500, "0000"));

        System.out.println("SUCCESSFUL WITHDRAWAL: "
                + wallet1.withdraw(500, "1234"));

        System.out.println("SUCCESSFUL TRANSFER: "
                + wallet1.transfer(wallet2, 1000, "1234"));

        System.out.println("WITHDRAWAL ABOVE BALANCE: "
                + wallet2.withdraw(5000, "5678"));

        System.out.println("DAILY LIMIT TEST: "
                + wallet1.withdraw(4000, "1234"));

        System.out.println("CHANGE PIN: "
                + wallet1.changePin("1234", "9999"));

        try {
            MoMoWallet invalidWallet =
                    new MoMoWallet("Invalid User", "1234567890", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("INVALID PHONE CAUGHT: "
                    + e.getMessage());
        }

        System.out.println("\nFINAL WALLETS:");
        System.out.println(wallet1);
        System.out.println(wallet2);
    }
    
}
