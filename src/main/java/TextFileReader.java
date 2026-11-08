import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.stream.Stream;

public class TextFileReader {
    public static ArrayList<String[]> read(String filename) throws IOException {
        ArrayList<String[]> content = new ArrayList<>();
        // Read the file line-by-line
        try (Stream<String> lines = Files.lines(Path.of("src/main/resources/" + filename))) {
            lines.forEach(line -> {
                String[] columns = line.split(" \\| "); // Split the line using the delimiter
                if (columns.length > 1) content.add(columns); // Record the split line (exclude if blank)
            });
        }
        return content;
    }
}
