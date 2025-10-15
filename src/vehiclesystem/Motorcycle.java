package vehiclesystem;

public class Motorcycle extends Vehicle {
    private int engineCC;
    
    // Constructor:
    public Motorcycle(String model, int engineCC) {
        super(model);
        this.engineCC = engineCC;
    }
    
    // Implementation of abstract method
    @Override
    public void startEngine() {
        System.out.println("Motorcycle engine started");
    }
}
