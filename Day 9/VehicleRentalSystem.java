interface Insurable {
    double calculateInsurance();

    String getInsuranceDetails();
}

abstract class Vehicle implements Insurable {
    private String vehicleNumber;
    private String type;
    private double rentalRate;
    private String insurancePolicy;

    public Vehicle(String number, String type, double rate, String policy) {
        this.vehicleNumber = number;
        this.type = type;
        this.rentalRate = rate;
        this.insurancePolicy = policy;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getType() {
        return type;
    }

    public double getRentalRate() {
        return rentalRate;
    }

    public String getInsurancePolicy() {
        return "Policy Number: [PROTECTED]";
    }

    public abstract double calculateRentalCost(int days);

    public void showDetails(int days) {
        System.out.println("Vehicle No: " + vehicleNumber);
        System.out.println("Type: " + type);
        System.out.println("Rental Rate per Day: " + rentalRate);
        System.out.println("Rental Cost (" + days + " days): " + calculateRentalCost(days));
        System.out.println("Insurance: " + calculateInsurance());
        System.out.println(getInsuranceDetails());
        System.out.println("------------------------");
    }
}

class Car extends Vehicle {
    public Car(String number, double rate, String policy) {
        super(number, "Car", rate, policy);
    }

    public double calculateRentalCost(int days) {
        return getRentalRate() * days;
    }

    public double calculateInsurance() {
        return getRentalRate() * 0.1;
    }

    public String getInsuranceDetails() {
        return "Car Insurance: 10% of rental rate";
    }
}

class Bike extends Vehicle {
    public Bike(String number, double rate, String policy) {
        super(number, "Bike", rate, policy);
    }

    public double calculateRentalCost(int days) {
        return getRentalRate() * days * 0.9;
    }

    public double calculateInsurance() {
        return getRentalRate() * 0.05;
    }

    public String getInsuranceDetails() {
        return "Bike Insurance: 5% of rental rate";
    }
}

class Truck extends Vehicle {
    public Truck(String number, double rate, String policy) {
        super(number, "Truck", rate, policy);
    }

    public double calculateRentalCost(int days) {
        return getRentalRate() * days + 500;
    }

    public double calculateInsurance() {
        return getRentalRate() * 0.15;
    }

    public String getInsuranceDetails() {
        return "Truck Insurance: 15% of rental rate";
    }
}

public class VehicleRentalSystem {
    public static void main(String[] args) {
        Vehicle v1 = new Car("CAR101", 2000, "C-INS-12345");
        Vehicle v2 = new Bike("BIKE202", 500, "B-INS-67890");
        Vehicle v3 = new Truck("TRUCK303", 5000, "T-INS-54321");
        Vehicle[] vehicles = { v1, v2, v3 };
        for (Vehicle v : vehicles) {
            v.showDetails(5);
        }
    }
}
