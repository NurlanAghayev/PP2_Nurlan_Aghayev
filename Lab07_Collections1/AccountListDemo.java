import java.util.*;

class Account implements Comparable<Account> {
    String firstName, lastName;
    double balance;

    Account(String firstName, String lastName, double balance) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.balance = balance;
    }

    String fullName() { return firstName + " " + lastName; }

    @Override
    public int compareTo(Account other) {
        return this.fullName().compareToIgnoreCase(other.fullName());
    }

    @Override
    public String toString() {
        return fullName() + " ($" + balance + ")";
    }
}

public class AccountListDemo {
    public static void main(String[] args) {
        List<Account> accounts = new ArrayList<>(List.of(
            new Account("Nurlan", "Aghayev", 500),
            new Account("Ali", "Aliyev", 1200),
            new Account("Leyla", "Mammadova", 300)
        ));
        Collections.sort(accounts);
        System.out.println("By name: " + accounts);

        accounts.sort(Comparator.comparingDouble(a -> a.balance));
        System.out.println("By balance: " + accounts);
    }
}
