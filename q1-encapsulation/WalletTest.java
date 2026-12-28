// Name: Gerrard Noah | Student ID: 22445044 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234", 3000);
        MoMoWallet kojo = new MoMoWallet("Kojo Asare", "0559876543", "5678", 500);

        System.out.println("Valid deposit: " + ama.deposit(1000));
        System.out.println("Invalid deposit: " + ama.deposit(-50));
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(200, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer to Kojo: " + ama.transfer(kojo, 1000, "1234"));
        System.out.println("Withdrawal above balance: " + ama.withdraw(10000, "1234"));
        System.out.println("Daily limit test: " + ama.withdraw(4000, "1234"));
        System.out.println("Change PIN: " + ama.changePin("1234", "4321"));
        try {
            new MoMoWallet("Test", "12345", "1111", 0);
        } catch (IllegalArgumentException ex) {
            System.out.println("Invalid phone caught: " + ex.getMessage());
        }
        System.out.println(ama);
        System.out.println(kojo);
        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kojo transactions: " + kojo.getTransactionCount());
    }
}
