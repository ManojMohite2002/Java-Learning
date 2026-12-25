import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Library {
    private final Set<String> catalog = new LinkedHashSet<>();
    private final Set<String> issued = new LinkedHashSet<>();

    public boolean add(String title) {
        return title != null && !title.isBlank() && catalog.add(title);
    }

    public boolean issue(String title) {
        return catalog.contains(title) && issued.add(title);
    }

    public boolean returnBook(String title) {
        return issued.remove(title);
    }

    public List<String> available() {
        return catalog.stream().filter(title -> !issued.contains(title)).toList();
    }

    public List<String> search(String text) {
        return available().stream().filter(t -> t.toLowerCase(java.util.Locale.ROOT)
                .contains(text.strip().toLowerCase(java.util.Locale.ROOT))).toList();
    }

    public static void main(String[] args) {
        Library shelf = new Library();
        shelf.add("Algorithms");
        shelf.add("Java");
        shelf.issue("Algorithms");
        System.out.println("On shelf: " + shelf.available());
        shelf.returnBook("Algorithms");
        System.out.println("Returned: " + shelf.available());
    }
}
