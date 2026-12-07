public class PP05_Car {
    private String owner;
    private String brand;
    private String serialNumber;
    private double fuel;
    private boolean running;

    public PP05_Car(String owner, String brand, String serialNumber, double fuel) {
        this.owner = owner;
        this.brand = brand;
        this.serialNumber = serialNumber;
        this.fuel = fuel;
        this.running = false;
    }

    public String getOwner() { return owner; }

    public String getSerialNumber() { return serialNumber; }

    public boolean isRunning() { return running; }

    public void start() {
        if (fuel > 0) {
            running = true;
            System.out.println(brand + " started.");
        } else {
            System.out.println("No fuel! Cannot start.");
        }
    }

    public void stop() {
        running = false;
        System.out.println(brand + " stopped.");
    }

    public double checkFuel() {
        System.out.println("Fuel level: " + fuel + " L");
        return fuel;
    }

    public static void main(String[] args) {
        PP05_Car car = new PP05_Car("Rahim", "Toyota", "SN-1234", 25.5);
        System.out.println("Owner: " + car.getOwner());
        System.out.println("Serial number: " + car.getSerialNumber());
        car.start();
        System.out.println("Running: " + car.isRunning());
        car.checkFuel();
        car.stop();
        System.out.println("Running: " + car.isRunning());
    }
}