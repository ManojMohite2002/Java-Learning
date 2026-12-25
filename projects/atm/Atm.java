import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Atm {
    static final class Account {
        private long balance;
        private final List<Long> entries = new ArrayList<>();

        long balance() { return balance; }
        List<Long> history() { return List.copyOf(entries); }

        private void record(long delta) {
            balance = Math.addExact(balance, delta);
            entries.add(delta);
        }

        void deposit(long amount) {
            if (amount <= 0) throw new IllegalArgumentException("Use a positive amount");
            record(amount);
        }

        void withdraw(long amount) {
            if (amount <= 0 || amount > balance) throw new IllegalArgumentException("Invalid withdrawal");
            record(-amount);
        }

        void transfer(long amount, Account recipient) {
            if (recipient == null || recipient == this) throw new IllegalArgumentException("Invalid recipient");
            Math.addExact(recipient.balance, amount);
            withdraw(amount);
            recipient.deposit(amount);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Account mine = new Account();
        Account other = new Account();
        System.out.println("Commands: deposit N, withdraw N, transfer N, history, quit (N in cents)");
        while (input.hasNextLine()) {
            String[] parts = input.nextLine().trim().split("\\s+");
            if (parts[0].equals("quit")) return;
            try {
                if (parts[0].equals("history")) {
                    System.out.println(mine.history());
                } else {
                    if (parts.length != 2) throw new IllegalArgumentException("Include the amount");
                    long amount = Long.parseLong(parts[1]);
                    switch (parts[0]) {
                        case "deposit" -> mine.deposit(amount);
                        case "withdraw" -> mine.withdraw(amount);
                        case "transfer" -> mine.transfer(amount, other);
                        default -> throw new IllegalArgumentException("Unknown command");
                    }
                }
            } catch (IllegalArgumentException | ArithmeticException invalid) {
                System.out.println("Rejected: " + invalid.getMessage());
            }
            System.out.println("Balance: " + mine.balance() + " | Recipient: " + other.balance());
        }
    }
}
