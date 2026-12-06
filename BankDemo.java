
class BankAccount {
    int accountId;
    String accountHolder;
    double balance;

    void setDetails(int id, String name, double b) {
        accountId = id;
        accountHolder = name;
        balance = b;
    }

    void deposit(double amount) {
        balance = balance + amount;
    }

    void withdraw(double amount) {
        balance = balance - amount;
    }

    void display() {
        System.out.println("Account ID: " + accountId);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

public class BankDemo {
    public static void main(String args[]) {
        BankAccount b1 = new BankAccount();

        b1.setDetails(101, "Anitha", 5000);

        b1.deposit(2000);
        b1.withdraw(1000);

        b1.display();
    }
}
