public class GenericBox {
    record Box<T>(T value) {}
    public static void main(String[] args) throws Exception {
        System.out.println(new Box<>("SKU-4").value());
    }
}
