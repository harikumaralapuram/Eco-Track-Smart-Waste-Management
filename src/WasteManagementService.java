import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class WasteManagementService {
    private final Path dataFile;

    public WasteManagementService(String filePath) throws IOException {
        dataFile = Path.of(filePath);
        if (dataFile.getParent() != null) Files.createDirectories(dataFile.getParent());
        if (!Files.exists(dataFile)) Files.createFile(dataFile);
    }

    public List<WasteRecord> getAllRecords() throws IOException {
        List<WasteRecord> records = new ArrayList<>();
        for (String line : Files.readAllLines(dataFile)) {
            if (!line.isBlank()) {
                try { records.add(WasteRecord.fromFileLine(line)); }
                catch (RuntimeException ex) {
                    System.out.println("Skipping an invalid line in the data file.");
                }
            }
        }
        return records;
    }

    public boolean addRecord(WasteRecord record) throws IOException {
        if (findById(record.getId()) != null) return false;
        Files.writeString(dataFile, record.toFileLine() + System.lineSeparator(),
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        return true;
    }

    public WasteRecord findById(String id) throws IOException {
        for (WasteRecord record : getAllRecords())
            if (record.getId().equalsIgnoreCase(id)) return record;
        return null;
    }

    public boolean updateStatus(String id, String status) throws IOException {
        List<WasteRecord> records = getAllRecords();
        boolean found = false;
        for (WasteRecord record : records) {
            if (record.getId().equalsIgnoreCase(id)) {
                record.setCollectionStatus(status);
                found = true;
                break;
            }
        }
        if (found) saveAll(records);
        return found;
    }

    public boolean deleteRecord(String id) throws IOException {
        List<WasteRecord> records = getAllRecords();
        boolean removed = records.removeIf(r -> r.getId().equalsIgnoreCase(id));
        if (removed) saveAll(records);
        return removed;
    }

    public List<WasteRecord> findByType(String type) throws IOException {
        List<WasteRecord> matches = new ArrayList<>();
        for (WasteRecord record : getAllRecords())
            if (record.getWasteType().equalsIgnoreCase(type)) matches.add(record);
        return matches;
    }

    public double getTotalQuantity() throws IOException {
        double total = 0;
        for (WasteRecord record : getAllRecords()) total += record.getQuantityKg();
        return total;
    }

    private void saveAll(List<WasteRecord> records) throws IOException {
        List<String> lines = new ArrayList<>();
        for (WasteRecord record : records) lines.add(record.toFileLine());
        Files.write(dataFile, lines, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }
}
