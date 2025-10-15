package vehiclesystem;

public class Main {
    public static void main(String[] args) {
        // Create Car instance
        Car myCar = new Car("Toyota Camry", 4);
        System.out.println(myCar.getVehicleInfo());
        myCar.startEngine();
        
        System.out.println();
        
        // Create Motorcycle instance
        Motorcycle myBike = new Motorcycle("Honda CBR", 600);
        System.out.println(myBike.getVehicleInfo());
        myBike.startEngine();
    }
}
