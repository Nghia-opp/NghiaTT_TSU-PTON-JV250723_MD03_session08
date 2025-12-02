package Exercise04;

public class BankAccount implements IBank{
    private String accountId;
    private double balance;
    private String useName;
    private String phoneNumber;

    public BankAccount() {
    }

    public BankAccount(String accountId, String useName, String phoneNumber) {
        this.accountId = accountId;
        this.balance = 0.0;
        this.useName = useName;
        this.phoneNumber = phoneNumber;
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getUseName() {
        return useName;
    }

    public void setUseName(String useName) {
        this.useName = useName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Da rut tien: "+amount);
    }

    @Override
    public void withdraw(double amount) {
        if(amount <= balance){
            balance -= amount;
            System.out.println("Da rut tien: "+amount);
        }else {
            System.out.println("Khong du so du de rut");
        }
    }

    public void displayBalance(){
        System.out.println("Số dư tài khoản (" + accountId + "): " +balance);
    }
}
