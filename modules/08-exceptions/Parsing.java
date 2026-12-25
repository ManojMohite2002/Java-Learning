public class Parsing {
    public static void main(String[] args) throws Exception {
        try { Integer.parseInt("3x"); }
        catch (NumberFormatException ex) { System.out.println("Invalid quantity"); }
    }
}
