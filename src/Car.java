public class Car extends Vehicle {

    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        if (doors <= 0) {
            throw new IllegalArgumentException("Number of doors must be positive");
        }
        if (fuelType == null || fuelType.isBlank()) {
            throw new IllegalArgumentException("Fuel type cannot be empty");
        }
        this.doors = doors;
        this.fuelType = fuelType;
    }

    public int getDoors() {
        return doors;
    }

    public String getFuelType() {
        return fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " car: engine started with a key.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " car: engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors + ", Fuel type: " + fuelType);
    }
}
