
public class TV extends Product {

    private String screenType;
    private String resolution;
    private double displaySize;

    public TV(String itemNumber, String name, int quantity, double price,
              String screenType, String resolution, double displaySize) {

        super(itemNumber, name, quantity, price);
        this.screenType = screenType;
        this.resolution = resolution;
        this.displaySize = displaySize;
    }

    // Getters
    public String getScreenType() { 
    	return screenType; 
    }
    
    public String getResolution() { 
    	return resolution; 
    }

    public double getDisplaySize() { 
    	return displaySize; 
    }
    
    //Setters
    public void setScreenType(String screenType) { 
    	this.screenType = screenType; 
    }

    public void setResolution(String resolution) { 
    	this.resolution = resolution; 
    }

    public void setDisplaySize(double displaySize) { 
    	this.displaySize = displaySize; 
    }
    
  @Override
    public String toString() {
    	return super.toString() + String.format(
    		       "\n%-22s : %-10s\n" +
    		       "%-22s : %-10s\n" +
    		       "%-22s : %-10.1f",
    		       "Screen type", screenType,
    		       "Resolution", resolution,
    		       "Display size", displaySize
    		);
    }
}