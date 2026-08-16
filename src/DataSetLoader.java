import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class DataSetLoader {
    public static List<Record> load(String filePath) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(filePath));
        List<Record> records = new ArrayList<>();

        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;
            String[] parts = line.split(",");
            if (parts.length != 7) {
                throw new IOException("Invalid row at line " + (i + 1));
            }

            double[] features = new double[6];
            for (int j = 0; j < 6; j++) features[j] = Double.parseDouble(parts[j]);
            int label = Integer.parseInt(parts[6]);
            records.add(new Record(features, label));
        }
        return records;
    }
}
