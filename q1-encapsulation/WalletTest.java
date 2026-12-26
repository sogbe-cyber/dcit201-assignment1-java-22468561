// Name: Sogbe Christopher | ID: 22468561 | Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet a = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet b = new MoMoWallet("Kofi Boateng", "0559876543", "5678");

        System.out.println("Valid deposit: " + a.deposit(10000));
        System.out.println("Invalid deposit: " + a.deposit(-50));
        System.out.println("Wrong PIN: " + a.withdraw(100, "0000"));
        System.out.println("Good withdrawal: " + a.withdraw(500, "1234"));
        System.out.println("Transfer: " + a.transfer(b, 200, "1234"));
        System.out.println("More than balance: " + a.withdraw(20000, "1234"));
        System.out.println("Over daily limit: " + a.withdraw(4500, "1234"));
        System.out.println("PIN change: " + a.changePin("1234", "4321"));

        try {
            new MoMoWallet("Bad User", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println(a);
        System.out.println(b);
    }
}
