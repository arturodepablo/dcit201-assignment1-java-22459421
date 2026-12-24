// Name: Paul Arthur  ID: 22459421  Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet paulWallet = new MoMoWallet("W-001", "Paul Arthur", "0244123456", "1234", 500.0);
        MoMoWallet amaWallet = new MoMoWallet("W-002", "Ama Mensah", "0559876543", "4321", 500.0);

        System.out.println("Deposit 1000: " + paulWallet.deposit(1000));
        System.out.println("Withdraw 300 (wrong PIN): " + paulWallet.withdraw(300, "9999"));
        System.out.println("Withdraw 300 (right PIN): " + paulWallet.withdraw(300, "1234"));
        System.out.println("Transfer 250 to Ama: " + paulWallet.transfer(amaWallet, 250, "1234"));
        System.out.println("Over-limit withdraw 100: " + paulWallet.withdraw(100, "1234"));
        System.out.println("Change PIN: " + paulWallet.changePin("1234", "2468"));

        System.out.println(paulWallet);
        System.out.println(amaWallet);

        try {
            new MoMoWallet("W-003", "Bad Phone", "12345", "1111", 200.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
    }
}