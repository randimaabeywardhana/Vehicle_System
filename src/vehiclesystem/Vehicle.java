package vehiclesystem;

public abstract class Vehicle {
    private String model;
    
    // Constructor to initialize the model
    public Vehicle(String model) {
        this.model = model;
    }
    
    // Abstract method
    public abstract void startEngine();
    
    // Concrete method
    public String getVehicleInfo() {
        return "Model: " + model;
    }
}
