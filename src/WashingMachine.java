public class WashingMachine extends Product {

    private double loadCapacity;
    private String washerType;

    // Default constructor
    public WashingMachine() {
        super();
        this.loadCapacity = 0.0;
        this.washerType = "";
    }

    // Parameterized constructor
    public WashingMachine(String itemNumber, String name, int quantity, double price,
                          double loadCapacity, String washerType) {
        super(itemNumber, name, quantity, price);
        this.loadCapacity = loadCapacity;
        this.washerType = washerType;
    }

    // Getters
    public double getLoadCapacity() {
        return loadCapacity;
    }

    public String getWasherType() {
        return washerType;
    }

    // Setters
    public void setLoadCapacity(double loadCapacity) {
        if (loadCapacity >= 0) {
            this.loadCapacity = loadCapacity;
        }
    }

    public void setWasherType(String washerType) {
        this.washerType = washerType;
    }

    // Override toString
    @Override
    public String toString() {
        return super.toString() + String.format(
            "\n%-22s : %-15s\n" +
            "%-22s : %-10.1f\n" +
            "%-22s : %-15s",
            "Product type", "Washing Machine",
            "Load capacity (kg)", loadCapacity,
            "Washer type", washerType
        );
    }
}