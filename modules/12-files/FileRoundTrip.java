public class FileRoundTrip {
    public static void main(String[] args) throws Exception {
        var path = java.nio.file.Files.createTempFile("lesson", ".txt");
        try {
            java.nio.file.Files.writeString(path, "invoice");
            System.out.println(java.nio.file.Files.readString(path));
        } finally { java.nio.file.Files.deleteIfExists(path); }
    }
}
