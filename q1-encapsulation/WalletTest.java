// Name: Agyemang Rendolf | Student ID: 22480966 | Question: 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Owusu", "0209876543", "5678");

        System.out.println("Valid deposit: " + ama.deposit(6000.00));
        System.out.println("Invalid deposit: " + ama.deposit(0.00));
        System.out.println("Withdrawal with wrong PIN: " + ama.withdraw(100.00, "9999"));
        System.out.println("Successful withdrawal: " + ama.withdraw(1000.00, "1234"));
        System.out.println("Transfer to Kwame: " + ama.transfer(kwame, 2000.00, "1234"));
        System.out.println("Withdrawal above balance: " + ama.withdraw(3500.00, "1234"));
        System.out.println("Withdrawal above daily limit: " + ama.withdraw(2500.00, "1234"));
        System.out.println("PIN change: " + ama.changePin("1234", "4321"));
        System.out.println("Withdrawal with new PIN: " + ama.withdraw(50.00, "4321"));

        try {
            new MoMoWallet("Invalid User", "1234567890", "1111");
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid phone caught: " + exception.getMessage());
        }

        System.out.println("Final wallets:");
        System.out.println(ama);
        System.out.println(kwame);
    }
}