public class Shelf {
    public static void main(String[] args) {
        String[] books = {"Java", null, "SQL"};
        int count = 0;
        for (String book : books) {
            if (book != null) count++;
        }
        System.out.println(count);
    }
}
