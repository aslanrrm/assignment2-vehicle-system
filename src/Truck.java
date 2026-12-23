public class Truck extends Vehicle {

    private double capacity; // in tons
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        if (numAxles < 2) {
            throw new IllegalArgumentException("A truck must have at least 2 axles");
        }
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    public double getCapacity() {
        return capacity;
    }

    public int getNumAxles() {
        return numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " truck: diesel engine started, checking air brakes.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " truck: engine stopped, parking brake is on.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Capacity: " + capacity + " t, Axles: " + numAxles);
    }
}
