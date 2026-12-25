public class Hints {
    static String compare(int guess, int answer) {
        if (guess == answer) return "Correct";
        return guess < answer ? "Higher" : "Lower";
    }
    public static void main(String[] args) {
        System.out.println(compare(12, 42));
    }
}
