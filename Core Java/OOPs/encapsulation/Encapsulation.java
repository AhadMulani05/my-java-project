package encapsulation;

class BankAccount {
    private double balance;

    public void deposit(double amount) {
        if(amount > 0) {
            balance += amount;
            System.out.println("Deposite Succesfully");
        }
        else {
            System.out.println("Invalid deposite amount");
        }
    }

    public void creadit(double amount) {
        if(amount <= balance) {
            balance -= amount;
            System.out.println("Creadited Successfully");
        }
        else {
            System.out.println("Invalid amount ok");
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();

        acc.deposit(5000);
        acc.deposit(-500);

        acc.creadit(1000);
        acc.creadit(2000);

        System.out.println("Current Balance: " + acc.getBalance());
    }
}
