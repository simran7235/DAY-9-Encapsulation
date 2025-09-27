interface GPS {
    String getCurrentLocation();

    void updateLocation(String newLocation);
}

abstract class Vehicle {
    private String vehicleId;
    private String driverName;
    private double ratePerKm;
    private String currentLocation;

    public Vehicle(String vehicleId, String driverName, double ratePerKm, String currentLocation) {
        this.vehicleId = vehicleId;
        this.driverName = driverName;
        this.ratePerKm = ratePerKm;
        this.currentLocation = currentLocation;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public String getDriverName() {
        return driverName;
    }

    public double getRatePerKm() {
        return ratePerKm;
    }

    protected String getCurrentLocationValue() {
        return currentLocation;
    }

    protected void setCurrentLocationValue(String newLocation) {
        this.currentLocation = newLocation;
    }

    public void getVehicleDetails() {
        System.out.println("Vehicle ID: " + vehicleId + ", Driver: " + driverName + ", Rate/km: " + ratePerKm
                + ", Location: " + currentLocation);
    }

    public abstract double calculateFare(double distance);
}

class Car extends Vehicle implements GPS {
    public Car(String vehicleId, String driverName, double ratePerKm, String currentLocation) {
        super(vehicleId, driverName, ratePerKm, currentLocation);
    }

    @Override
    public double calculateFare(double distance) {
        return distance * getRatePerKm();
    }

    @Override
    public String getCurrentLocation() {
        return getCurrentLocationValue();
    }

    @Override
    public void updateLocation(String newLocation) {
        setCurrentLocationValue(newLocation);
    }
}

class Bike extends Vehicle implements GPS {
    public Bike(String vehicleId, String driverName, double ratePerKm, String currentLocation) {
        super(vehicleId, driverName, ratePerKm, currentLocation);
    }

    @Override
    public double calculateFare(double distance) {
        return (distance * getRatePerKm()) - 10;
    }

    @Override
    public String getCurrentLocation() {
        return getCurrentLocationValue();
    }

    @Override
    public void updateLocation(String newLocation) {
        setCurrentLocationValue(newLocation);
    }
}

class Auto extends Vehicle implements GPS {
    public Auto(String vehicleId, String driverName, double ratePerKm, String currentLocation) {
        super(vehicleId, driverName, ratePerKm, currentLocation);
    }

    @Override
    public double calculateFare(double distance) {
        return (distance * getRatePerKm()) + 20;
    }

    @Override
    public String getCurrentLocation() {
        return getCurrentLocationValue();
    }

    @Override
    public void updateLocation(String newLocation) {
        setCurrentLocationValue(newLocation);
    }
}

public class RideHailingApp {

    public static void processRide(Vehicle vehicle, double distance) {
        vehicle.getVehicleDetails();
        double fare = vehicle.calculateFare(distance);
        System.out.println("Fare for " + distance + " km: " + fare);
        System.out.println("------------------------------------");
    }

    public static void main(String[] args) {
        Vehicle car = new Car("C101", "Simran", 15, "Sector 17");
        Vehicle bike = new Bike("B202", "Raghav", 10, "Sector 22");
        Vehicle auto = new Auto("A303", "Swati", 12, "Sector 35");
        processRide(car, 10);
        processRide(bike, 8);
        processRide(auto, 12);
        GPS gpsCar = (GPS) car;
        gpsCar.updateLocation("Sector 19");
        System.out.println("Car new location: " + gpsCar.getCurrentLocation());
    }
}
