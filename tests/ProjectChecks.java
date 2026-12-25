import java.util.List;
import java.util.Random;

public class ProjectChecks {
    static int count;

    static void check(boolean ok, String message) {
        if (!ok) throw new AssertionError(message);
        count++;
    }

    static void reject(Runnable action) {
        try {
            action.run();
            throw new AssertionError("Expected rejection");
        } catch (IllegalArgumentException | ArithmeticException expected) {
            count++;
        }
    }

    public static void main(String[] args) {
        Random low = new Random() { public int nextInt(int bound) { return 0; } };
        Random high = new Random() { public int nextInt(int bound) { return bound - 1; } };
        check(NumberGuessingGame.target(low) == 1, "minimum");
        check(NumberGuessingGame.target(high) == 100, "maximum");
        check(NumberGuessingGame.hint(100, 100).equals("Correct"), "match");
        check(NumberGuessingGame.hint(1, 2).equals("Higher"), "low");
        check(NumberGuessingGame.hint(3, 2).equals("Lower"), "high");
        reject(() -> NumberGuessingGame.hint(0, 42));
        reject(() -> NumberGuessingGame.hint(101, 42));

        Library l = new Library();
        check(l.add("Java") && !l.add("Java"), "unique");
        check(!l.issue("Missing"), "missing");
        check(l.issue("Java") && !l.issue("Java"), "one loan");
        check(l.available().isEmpty(), "empty");
        check(l.returnBook("Java") && !l.returnBook("Java"), "one return");
        check(l.available().equals(List.of("Java")), "restored");

        var a = new Atm.Account();
        var b = new Atm.Account();
        a.deposit(500);
        reject(() -> a.withdraw(-1));
        reject(() -> a.deposit(0));
        reject(() -> a.withdraw(501));
        reject(() -> a.transfer(10, a));
        a.transfer(200, b);
        check(a.balance() == 300 && b.balance() == 200, "transfer");
        check(a.history().equals(List.of(500L, -200L)), "history");
        b.deposit(Long.MAX_VALUE - 200);
        reject(() -> a.transfer(1, b));
        check(a.balance() == 300, "failed transfer leaves balance unchanged");
        System.out.println(count + " project checks passed");
    }
}
