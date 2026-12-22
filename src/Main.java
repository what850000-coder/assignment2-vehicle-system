public class Main {
    public static void main(String[] args) {
        // Create vehicles
        Car car = new Car("Toyota Camry", 2021, 4, "Petrol");
        Motorcycle bike = new Motorcycle("Honda CB500", 2020, false);
        Truck truck = new Truck("Volvo FH", 2019, 18.5, 4);

        // Create drivers (driver1 is shared between car and bike)
        Driver driver1 = new Driver("Alex Brown", "KZ-102938");
        Driver driver2 = new Driver("Sam Wilson", "KZ-564738");

        car.setDriver(driver1);
        bike.setDriver(driver1);
        truck.setDriver(driver2);

        Vehicle[] vehicles = {car, bike, truck};

        for (int i = 0; i < vehicles.length; i++) {
            Vehicle v = vehicles[i];
            if (v != null) {
                System.out.println("------------------------");
                v.startEngine();
                v.displayInfo();
                v.stopEngine();
                v.displayDriver();
            }
        }
    }
}
