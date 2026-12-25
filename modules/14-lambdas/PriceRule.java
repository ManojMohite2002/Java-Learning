public class PriceRule {
    public static void main(String[] args) throws Exception {
        java.util.function.IntUnaryOperator discount = n -> n - n / 10;
        System.out.println(discount.applyAsInt(200));
    }
}
