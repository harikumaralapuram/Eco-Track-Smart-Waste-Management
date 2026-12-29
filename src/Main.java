import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            WasteManagementService service = new WasteManagementService("data/waste-records.txt");
            System.out.println("==============================================");
            System.out.println("       ECO-TRACK: SMART WASTE MONITORING");
            System.out.println("==============================================");
            boolean running = true;
            while (running) {
                showMenu();
                int choice = readInt("Enter your choice: ");
                try {
                    switch (choice) {
                        case 1 -> addRecord(service);
                        case 2 -> viewRecords(service);
                        case 3 -> searchByType(service);
                        case 4 -> updateStatus(service);
                        case 5 -> deleteRecord(service);
                        case 6 -> showSummary(service);
                        case 7 -> {
                            running = false;
                            System.out.println("Thank you for using Eco-Track!");
                        }
                        default -> System.out.println("Invalid choice. Select 1 to 7.");
                    }
                } catch (IOException ex) {
                    System.out.println("File operation failed: " + ex.getMessage());
                }
                System.out.println();
            }
        } catch (IOException ex) {
            System.out.println("Unable to open the waste records file: " + ex.getMessage());
        }
    }

    private static void showMenu() {
        System.out.println("--------------- MAIN MENU ----------------");
        System.out.println("1. Add Waste Record");
        System.out.println("2. View All Waste Records");
        System.out.println("3. Search by Waste Type");
        System.out.println("4. Update Collection Status");
        System.out.println("5. Delete Waste Record");
        System.out.println("6. View Monitoring Summary");
        System.out.println("7. Exit");
        System.out.println("------------------------------------------");
    }

    private static void addRecord(WasteManagementService service) throws IOException {
        System.out.println("\\n--- Add Waste Record ---");
        System.out.print("Record ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Collection Location: ");
        String location = scanner.nextLine().trim();
        System.out.print("Waste Type (Wet/Dry/Plastic/E-Waste): ");
        String type = scanner.nextLine().trim();
        double quantity = readDouble("Quantity (kg): ");
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }
        WasteRecord record = new WasteRecord(id, location, type, quantity, "Pending");
        if (service.addRecord(record)) System.out.println("Waste record added successfully.");
        else System.out.println("A record with this ID already exists.");
    }

    private static void viewRecords(WasteManagementService service) throws IOException {
        List<WasteRecord> records = service.getAllRecords();
        System.out.println("\\n--- Waste Monitoring Records ---");
        if (records.isEmpty()) {
            System.out.println("No waste records found.");
            return;
        }
        for (WasteRecord record : records) System.out.println(record);
    }

    private static void searchByType(WasteManagementService service) throws IOException {
        System.out.print("Enter waste type to search: ");
        String type = scanner.nextLine().trim();
        List<WasteRecord> matches = service.findByType(type);
        if (matches.isEmpty()) System.out.println("No records found for this waste type.");
        else for (WasteRecord record : matches) System.out.println(record);
    }

    private static void updateStatus(WasteManagementService service) throws IOException {
        System.out.print("Enter Record ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter status (Pending/Collected): ");
        String status = scanner.nextLine().trim();
        if (!status.equalsIgnoreCase("Pending") && !status.equalsIgnoreCase("Collected")) {
            System.out.println("Status must be Pending or Collected.");
            return;
        }
        if (service.updateStatus(id, status)) System.out.println("Collection status updated.");
        else System.out.println("Waste record not found.");
    }

    private static void deleteRecord(WasteManagementService service) throws IOException {
        System.out.print("Enter Record ID to delete: ");
        String id = scanner.nextLine().trim();
        if (service.deleteRecord(id)) System.out.println("Waste record deleted.");
        else System.out.println("Waste record not found.");
    }

    private static void showSummary(WasteManagementService service) throws IOException {
        List<WasteRecord> records = service.getAllRecords();
        int pending = 0, collected = 0;
        for (WasteRecord record : records) {
            if (record.getCollectionStatus().equalsIgnoreCase("Collected")) collected++;
            else pending++;
        }
        System.out.println("\\n--- Eco-Track Monitoring Summary ---");
        System.out.println("Total records: " + records.size());
        System.out.printf("Total waste recorded: %.2f kg%n", service.getTotalQuantity());
        System.out.println("Pending collections: " + pending);
        System.out.println("Completed collections: " + collected);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException ex) { System.out.println("Enter a valid whole number."); }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Double.parseDouble(scanner.nextLine().trim()); }
            catch (NumberFormatException ex) { System.out.println("Enter a valid quantity."); }
        }
    }
}
