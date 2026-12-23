public class ElectricCar extends Car {

    private int batteryCapacity;

    public ElectricCar(String brand, int year, int doors, int batteryCapacity) {
        super(brand, year, doors, "Electric");
        if (batteryCapacity <= 0) {
            throw new IllegalArgumentException("Battery capacity must be positive");
        }
        this.batteryCapacity = batteryCapacity;
    }

    public int getBatteryCapacity() {
        return batteryCapacity;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " electric car: motor is on, no engine sound.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " electric car: motor is off.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Battery: " + batteryCapacity + " kWh");
    }
}
