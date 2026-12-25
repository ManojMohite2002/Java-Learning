public class Titles {
    public static void main(String[] args) {
        var titles = new java.util.LinkedHashSet<String>();
        titles.add("SQL");
        titles.add("Java");
        System.out.println(titles.add("SQL"));
        System.out.println(titles);
    }
}
