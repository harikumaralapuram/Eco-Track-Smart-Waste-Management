public class WasteRecord {
    private final String id;
    private String location;
    private String wasteType;
    private double quantityKg;
    private String collectionStatus;

    public WasteRecord(String id, String location, String wasteType,
                       double quantityKg, String collectionStatus) {
        this.id = id;
        this.location = location;
        this.wasteType = wasteType;
        this.quantityKg = quantityKg;
        this.collectionStatus = collectionStatus;
    }

    public String getId() { return id; }
    public String getLocation() { return location; }
    public String getWasteType() { return wasteType; }
    public double getQuantityKg() { return quantityKg; }
    public String getCollectionStatus() { return collectionStatus; }

    public void setLocation(String location) { this.location = location; }
    public void setWasteType(String wasteType) { this.wasteType = wasteType; }
    public void setQuantityKg(double quantityKg) { this.quantityKg = quantityKg; }
    public void setCollectionStatus(String collectionStatus) { this.collectionStatus = collectionStatus; }

    public String toFileLine() {
        return String.join("|", clean(id), clean(location), clean(wasteType),
                String.valueOf(quantityKg), clean(collectionStatus));
    }

    public static WasteRecord fromFileLine(String line) {
        String[] p = line.split("\\|", -1);
        if (p.length != 5) throw new IllegalArgumentException("Invalid waste record");
        return new WasteRecord(p[0], p[1], p[2], Double.parseDouble(p[3]), p[4]);
    }

    private static String clean(String value) {
        return value == null ? "" : value.replace("|", "/").replace("\n", " ").trim();
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Location: %s | Type: %s | Quantity: %.2f kg | Status: %s",
                id, location, wasteType, quantityKg, collectionStatus);
    }
}
