package vehiclesystem;

public class Car extends Vehicle {
    private int numberOfDoors;
    
    // Constructor
    public Car(String model, int numberOfDoors) {
        super(model);  // Calls Vehicle's constructor
        this.numberOfDoors = numberOfDoors;
    }
    
    // Implementation of abstract method
    @Override
    public void startEngine() {
        System.out.println("Car engine started");
    }
}
