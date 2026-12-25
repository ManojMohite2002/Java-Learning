public class PositiveSum {
    public static void main(String[] args) throws Exception {
        System.out.println(java.util.stream.IntStream.of(5, -2, 9).filter(x -> x > 0).sum());
    }
}
