public class Exam {
    public static void main(String[] args) {
        var questions = new String[]{"Size of int in bits?", "2 + 3 * 4?", "First index in an array?"};
        var answers = new String[]{"32","14","0"};
        var input = new java.util.Scanner(System.in);
        long start = System.nanoTime();
        int points = 0;
        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);
            if (!input.hasNextLine()) break;
            String reply = input.nextLine().strip();
            if (System.nanoTime() - start > 60_000_000_000L) break;
            if (reply.equals(answers[i])) points++;
        }
        System.out.println(points + " / " + questions.length);
    }
}
