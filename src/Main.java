public class Main {

    public static void main(String[] args) {
        Car car = new Car("Toyota", 2021, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2019, false);
        Truck truck = new Truck("Volvo", 2018, 18.5, 3);
        ElectricCar electricCar = new ElectricCar("Tesla", 2023, 4, 75);

        Driver aslan = new Driver("Aslan", "KZ-102938");
        Driver adil = new Driver("Adil", "KZ-564738");

        car.setDriver(aslan);
        truck.setDriver(aslan);
        motorcycle.setDriver(adil);
        electricCar.setDriver(adil);

        Vehicle[] vehicles = {car, motorcycle, truck, electricCar};

        System.out.println("===== Vehicles =====");
        for (Vehicle vehicle : vehicles) {
            if (vehicle == null) {
                continue;
            }
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            System.out.println();
        }

        System.out.println("===== Drivers =====");
        for (Vehicle vehicle : vehicles) {
            if (vehicle != null) {
                System.out.print(vehicle.getBrand() + " -> ");
                vehicle.displayDriver();
            }
        }
        System.out.println("Vehicles driven by " + aslan.getName() + ": "
                + countVehicles(vehicles, aslan));

        System.out.println("\n===== Error Handling =====");
        Car newCar = new Car("Kia", 2024, 4, "Petrol");
        System.out.print(newCar.getBrand() + " -> ");
        newCar.displayDriver();
        try {
            new Truck("MAN", 2020, -5, 2);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }

    public static int countVehicles(Vehicle[] vehicles, Driver driver) {
        int count = 0;
        if (vehicles == null || driver == null) {
            return count;
        }
        for (Vehicle vehicle : vehicles) {
            if (vehicle != null && vehicle.getDriver() == driver) {
                count++;
            }
        }
        return count;
    }
}
