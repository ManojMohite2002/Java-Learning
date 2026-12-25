import java.nio.file.*;
import java.util.*;

public class Check {
    public static void main(String[] args) throws Exception {
        Path out = Files.createTempDirectory("java-learning-");
        try {
            var cmd = new ArrayList<>(List.of("javac", "--release", "17", "-encoding", "UTF-8", "-d", out.toString()));
            for (String root : List.of("modules", "projects", "tests")) {
                try (var paths = Files.walk(Path.of(root))) {
                    paths.filter(p -> p.toString().endsWith(".java")).map(Path::toString).forEach(cmd::add);
                }
            }
            if (new ProcessBuilder(cmd).inheritIO().start().waitFor() != 0) throw new AssertionError("Compilation failed");
            try (var paths = Files.walk(Path.of("modules"))) {
                for (Path file : paths.filter(p -> p.toString().endsWith(".java")).sorted().toList()) {
                    String name = file.getFileName().toString().replace(".java", "");
                    Process p = new ProcessBuilder("java", "-cp", out.toString(), name).redirectErrorStream(true).start();
                    String actual = new String(p.getInputStream().readAllBytes()).replace("\r\n", "\n").strip();
                    String expected = Files.readString(file.resolveSibling("expected.txt")).replace("\r\n", "\n").strip();
                    if (p.waitFor() != 0 || !expected.equals(actual)) throw new AssertionError(name + " returned " + actual);
                    System.out.println(name + " OK");
                }
            }
            if (new ProcessBuilder("java", "-cp", out.toString(), "ProjectChecks").inheritIO().start().waitFor() != 0)
                throw new AssertionError("Project tests failed");
        } finally {
            try (var paths = Files.list(out)) {
                for (Path p : paths.toList()) Files.delete(p);
            }
            Files.delete(out);
        }
    }
}
