package Exercise04;

public class Main {
    public static void main(String[] args) {
        BankAccount accountA = new BankAccount("A001","Nguyen Van A","0123456789");
        BankAccount accountB = new BankAccount("B001","Nguyen Van B","0123456789");

        accountA.deposit(1000);
        double tranferAmount = 300;
        accountA.withdraw(tranferAmount);
        accountB.deposit(tranferAmount);

        accountA.displayBalance();
        accountB.displayBalance();
    }
}
