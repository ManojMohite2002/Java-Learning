public class ViewModel {
    public static void main(String[] args) throws Exception {
        var request = java.util.Map.of("name", "Asha");
        System.out.println("Hello " + request.get("name"));
    }
}
