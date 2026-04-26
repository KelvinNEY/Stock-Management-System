
public class Refrigerator extends Product {

    private String doorDesign;
    private String color;
    private int capacity;

    public Refrigerator(String itemNumber, String name, int quantity, double price,
                        String doorDesign, String color, int capacity) {

        super(itemNumber, name, quantity, price);
        this.doorDesign = doorDesign;
        this.color = color;
        this.capacity = capacity;
    }

    // Getters
    public String getDoorDesign() { 
    	return doorDesign; 
    }
    
    public String getColor() { 
    	return color; 
    }

    public int getCapacity() { 
    	return capacity; 
    }
    
    //Setters
    public void setDoorDesign(String doorDesign) { 
    	this.doorDesign = doorDesign; 
    }
    
    public void setColor(String color) { 
    	this.color = color; 
    }
    
    public void setCapacity(int capacity) { 
    	this.capacity = capacity; 
    } 
    
  @Override
    public String toString() {
    	return super.toString() + String.format(
    		       "\n%-22s : %-15s\n" +
    		       "%-22s : %-10s\n" +
    		       "%-22s : %-5d",
    		       "Door design", doorDesign,
    		       "Color", color,
    		       "Capacity (Litres)", capacity
    		);
    }
}