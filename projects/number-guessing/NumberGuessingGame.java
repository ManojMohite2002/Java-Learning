import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    static int target(Random random) {
        return random.nextInt(100) + 1;
    }

    static String hint(int guess, int answer) {
        if (guess < 1 || guess > 100) throw new IllegalArgumentException("Expected 1 to 100");
        if (guess == answer) return "Correct";
        return guess < answer ? "Higher" : "Lower";
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        do {
            int answer = target(random);
            int limit = args.length > 0 && args[0].equals("hard") ? 7 : 10;
            int remaining = limit;
            while (remaining > 0) {
                System.out.println("Guess 1 to 100 (" + remaining + " attempts left)");
                if (!input.hasNextLine()) return;
                try {
                    String result = hint(Integer.parseInt(input.nextLine().trim()), answer);
                    System.out.println(result);
                    if (result.equals("Correct")) {
                        System.out.println("Score: " + remaining * 10);
                        break;
                    }
                    if (--remaining == 0) System.out.println("Answer: " + answer);
                } catch (IllegalArgumentException invalid) {
                    System.out.println("Enter a whole number from 1 to 100.");
                }
            }
            System.out.println("Play again? [y/N]");
        } while (input.hasNextLine() && input.nextLine().trim().equalsIgnoreCase("y"));
    }
}
