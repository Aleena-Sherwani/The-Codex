package Bank;
public class Main9 {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount(101, "Aleena", 5000);

        acc1.showAccountInfo();

        acc1.deposit(2000);
        acc1.withdraw(1500);
        acc1.withdraw(7000); // insufficient balance test

        acc1.deposit(500);

        acc1.showAccountInfo();
        System.out.println();
        acc1.showTransactions();
    }
}
