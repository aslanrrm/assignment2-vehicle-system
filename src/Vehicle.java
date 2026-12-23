/**
 * Abstract superclass for all vehicles.
 * It stores the common data and leaves the engine behaviour to subclasses.
 */
public abstract class Vehicle {

    // protected: subclasses can use these fields directly
    protected String brand;
    protected int year;

    public Vehicle(String brand, int year) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand cannot be empty");
        }
        if (year < 1886) { // the first car was built in 1886
            throw new IllegalArgumentException("Year is not valid: " + year);
        }
        this.brand = brand;
        this.year = year;
    }

    // Every subclass must provide its own version of these methods
    public abstract void startEngine();

    public abstract void stopEngine();

    // Concrete method: common for all vehicles, subclasses can extend it
    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }
}
