import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.stream.Stream;

public class TextFileReader {
    public static ArrayList<String[]> read(String filename) throws IOException {
        ArrayList<String[]> content = new ArrayList<>();

        // Read the file line-by-line
        try (Stream<String> lines = Files.lines(
                Path.of("src/main/resources/" + filename))) {

            lines.forEach(line -> {
                // Split the line using the delimiter
                String[] columns = line.split(" \\| ");

                // Record the split line
                // Exclude if blank or meant to be skipped
                if (columns.length > 1 && !columns[0].contains(">>>")) {
                    content.add(columns);
                }
            });
        }
        return content;
    }
}
