class InvalidAmountException extends RuntimeException {
    public InvalidAmountException(String message) {
        super(message);
    }
}

class BankAccount {
    private double balance;
    public BankAccount(double balance) { this.balance = balance; }
    public double getBalance() { return balance; }
    public void deposit(double amount) {
        if (amount <= 0) throw new InvalidAmountException("Deposit must be positive.");
        balance += amount;
    }
    public void withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            throw new InvalidAmountException("Cannot withdraw " + amount + " from balance " + balance);
        }
        balance -= amount;
    }
}

public class AccountExceptionDemo {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(100.0);
        try {
            acc.withdraw(150.0);
        } catch (InvalidAmountException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
