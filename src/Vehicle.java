public abstract class Vehicle {

    protected String brand;
    protected int year;

    private Driver driver;

    public Vehicle(String brand, int year) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand cannot be empty");
        }
        if (year < 1886) {
            throw new IllegalArgumentException("Year is not valid: " + year);
        }
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    boolean hasDriver() {
        return driver != null;
    }

    public void displayDriver() {
        if (hasDriver()) {
            driver.displayDriverInfo();
        } else {
            System.out.println("Driver: not assigned");
        }
    }
}
