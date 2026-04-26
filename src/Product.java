
public abstract class Product {

    private String itemNumber;
    private String name;
    private int quantity;
    private double price;
    private boolean isActive;

    // Default constructor
    public Product() {
        this.itemNumber = "";
        this.name = "";
        this.quantity = 0;
        this.price = 0.0;
        this.isActive = true;
    }

    // Parameterized constructor
    public Product(String itemNumber, String name, int quantity, double price) {
        this.itemNumber = itemNumber;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.isActive = true;
    }

    // Getters
    public String getItemNumber() { 
    	return itemNumber; 
    }
    
    public String getName() { 
    	return name; 
    }
    
    public int getQuantity() { 
    	return quantity; 
    }
    
    public double getPrice() { 
    	return price; 
    }
    
    public boolean isActive() { 
    	return isActive; 
    }

    // Setters
    
    public void setItemNumber(String itemNumber) {
        this.itemNumber = itemNumber;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setQuantity(int quantity) {
        if(quantity >= 0) 
        	this.quantity = quantity;
    }

    public void setPrice(double price) {
        if(price >= 0) 
        	this.price = price;
    }

    public void setActive(boolean active) {
        this.isActive = active;
    }

    // Calculate Inventory values
    public double getInventoryValue() {
        return price * quantity;
    }

    //add stock
    public void addStock(int qty) {
        if(!isActive) {
            System.out.println("Cannot add stock to discontinued product.");
        } else if(qty >= 0) {
            quantity += qty;
        }
    }

    //deduct stock
    public void deductStock(int qty) {
        if(qty >= 0 && qty <= quantity) {
            quantity -= qty;
        } else {
            System.out.println("Invalid quantity.");
        }
    }

   @Override
    public String toString() {
        return String.format(
            "%-22s : %-10s\n" +
            "%-22s : %-20s\n" +
            "%-22s : %-5d\n" +
            "%-22s : %-10.2f\n" +
            "%-22s : %-10.2f\n" +
            "%-22s : %-12s",
            "Item number", itemNumber,
            "Product name", name,
            "Quantity available", quantity,
            "Price (RM)", price,
            "Inventory value (RM)", getInventoryValue(),
            "Product status", (isActive ? "Active" : "Discontinued")
        );
    }
}