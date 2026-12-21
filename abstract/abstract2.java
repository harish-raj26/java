abstract class Account {
    int accountNumber;
    int balance;
    

    Account(int accountNumber,int balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
           }
    abstract void deposit();
    abstract void withdraw();
    abstract void checkBalance();
    void display() {
        System.out.println("Account Number: " + accountNumber );
    }
}
class SavingsAccount extends Account {
   
     SavingsAccount(int accountNumber, int balance) {
        super(accountNumber, balance);
    }
    void deposit() {
        System.out.println("Depositing to savings account: " + balance);
    }
    void withdraw() {
        System.out.println("Withdrawing from savings account: " + balance);
    }
    void checkBalance() {
        System.out.println("Checking balance of savings account: " + balance);
    }
}
class CurrentAccount extends Account {
    CurrentAccount(int accountNumber, int balance) {
        super(accountNumber, balance);
    }
    void deposit() {
        System.out.println("Depositing to current account: " + balance);
    }
    void withdraw() {
        System.out.println("Withdrawing from current account: " + balance);
    }
    void checkBalance() {
        System.out.println("Checking balance of current account: " + balance);
    }
}
public class abstract2 {
    public static void main(String[] args) {
        SavingsAccount s1 = new SavingsAccount(101, 1000);      
        CurrentAccount c1 = new CurrentAccount(102, 2000);
        s1.deposit();
        s1.withdraw();
        s1.checkBalance();
        c1.deposit();
        c1.withdraw();
        c1.checkBalance();
        s1.display();
        c1.display();
    }}