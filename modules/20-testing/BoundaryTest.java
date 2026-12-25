public class BoundaryTest {
    static boolean allowed(int n) { return n >= 1 && n <= 10; }
    public static void main(String[] args) throws Exception {
        if (!allowed(10) || allowed(11) || allowed(0)) throw new AssertionError();
        System.out.println("Boundaries passed");
    }
}
