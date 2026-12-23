public class Motorcycle extends Vehicle {

    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    public boolean hasSidecar() {
        return hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " motorcycle: engine started with a button.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " motorcycle: engine stopped, side stand is down.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Sidecar: " + (hasSidecar ? "yes" : "no"));
    }
}
