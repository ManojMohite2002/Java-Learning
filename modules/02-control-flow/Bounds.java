public class Bounds {
    public static void main(String[] args) {
        for (int n : new int[]{0, 1, 100, 101}) {
            if (n < 1 || n > 100) continue;
            System.out.println(n);
        }
    }
}
