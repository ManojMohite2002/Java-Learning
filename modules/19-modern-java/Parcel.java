public class Parcel {
    public static void main(String[] args) throws Exception {
        record Order(int units) {}
        Object item = new Order(4);
        if (item instanceof Order order) System.out.println(order.units());
    }
}
