import java.util.ArrayList;
import java.util.Scanner;

/**
 * Vehicle class representing a base vehicle in the rental system
 */
class Vehicle {
    private String vehicleId;
    private String brandName;
    private String model;
    private double rentPerDay;
    private boolean isAvailable;

    Vehicle(String vehicleId, String brandName, String model, double rentPerDay, boolean isAvailable) {
        this.vehicleId = vehicleId;
        this.brandName = brandName;
        this.model = model;
        this.rentPerDay = rentPerDay;
        this.isAvailable = true;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public double getRentPerDay() {
        return rentPerDay;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailability(boolean value) {
        isAvailable = value;
    }

    void showDetails() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Brand: " + brandName);
        System.out.println("Model: " + model);
        System.out.println("Rent Per Day: ₹" + String.format("%.2f", rentPerDay));
        System.out.println("Availability: " + (isAvailable ? "Available" : "Rented"));
    }
}

/**
 * Car class representing a car vehicle in the rental system
 */
class Car extends Vehicle {
    private int noOfSeats;

    public Car(String vehicleId, String brandName, String model, double rentPerDay, int noOfSeats) {
        super(vehicleId, brandName, model, rentPerDay, true);
        this.noOfSeats = noOfSeats;
    }

    public void showDetails() {
        super.showDetails();
        System.out.println("Number of Seats: " + noOfSeats);
    }
}

/**
 * Bike class representing a bike vehicle in the rental system
 */
class Bike extends Vehicle {
    private double engineCapacity;

    public Bike(String vehicleId, String brandName, String model, double rentPerDay, double engineCapacity) {
        super(vehicleId, brandName, model, rentPerDay, true);
        this.engineCapacity = engineCapacity;
    }

    public void showDetails() {
        super.showDetails();
        System.out.println("Engine Capacity: " + engineCapacity + " cc");
    }
}

/**
 * Customer class representing a rental customer
 */
class Customer {
    private String customerID;
    private String name;
    private String phoneNumber;

    public Customer(String customerID, String name, String phoneNumber) {
        this.customerID = customerID;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public String getCustomerID() {
        return customerID;
    }

    public void displayDetails() {
        System.out.println("Customer ID: " + customerID);
        System.out.println("Customer Name: " + name);
        System.out.println("Phone Number: " + phoneNumber);
    }
}

/**
 * Rental class representing a vehicle rental transaction
 */
class Rental {
    private Customer customer;
    private Vehicle vehicle;
    private int numberOfDays;
    private double totalCost;

    public Rental(Customer customer, Vehicle vehicle, int numberOfDays) {
        this.customer = customer;
        this.vehicle = vehicle;
        this.numberOfDays = numberOfDays;
        calculateTotalRent();
    }

    private void calculateTotalRent() {
        totalCost = vehicle.getRentPerDay() * numberOfDays;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getVehicleId() {
        return vehicle.getVehicleId();
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void showRentalSummary() {
        System.out.println("\n==================== RENTAL SUMMARY ====================");
        customer.displayDetails();
        vehicle.showDetails();
        System.out.println("Number of Days: " + numberOfDays);
        System.out.println("Total Cost: ₹" + String.format("%.2f", totalCost));
        System.out.println("=========================================================\n");
    }
}

/**
 * VehicleRentalSystem - Main class managing all rental operations
 */
public class VehicleRentalSystem {
    private ArrayList<Vehicle> vehicles;
    private ArrayList<Customer> customers;
    private ArrayList<Rental> rentedVehicles;
    Scanner sc = new Scanner(System.in);

    public VehicleRentalSystem() {
        vehicles = new ArrayList<>();
        customers = new ArrayList<>();
        rentedVehicles = new ArrayList<>();
    }

    public void addVehicles(Vehicle v) {
        vehicles.add(v);
    }

    public void addCustomer(Customer c) {
        customers.add(c);
    }

    public void addVehicle() {
        System.out.print("Enter Vehicle Type (1. Car | 2. Bike): ");
        int type = sc.nextInt();
        
        if (type != 1 && type != 2) {
            System.out.println("Invalid vehicle type!");
            return;
        }
        
        sc.nextLine();

        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Brand: ");
        String brand = sc.nextLine();

        System.out.print("Enter Model: ");
        String model = sc.nextLine();

        System.out.print("Enter Rent Per Day (₹): ");
        double rent = sc.nextDouble();
        
        if (rent <= 0) {
            System.out.println("Rent must be positive!");
            return;
        }

        if (type == 1) {
            System.out.print("Enter Number of Seats: ");
            int seats = sc.nextInt();
            if (seats <= 0) {
                System.out.println("Seats must be positive!");
                return;
            }
            vehicles.add(new Car(id, brand, model, rent, seats));
        } else {
            System.out.print("Enter Engine Capacity (cc): ");
            double cc = sc.nextDouble();
            if (cc <= 0) {
                System.out.println("Engine capacity must be positive!");
                return;
            }
            vehicles.add(new Bike(id, brand, model, rent, cc));
        }

        System.out.println("✓ Vehicle Added Successfully!\n");
    }

    public void showAvailableVehicles() {
        System.out.println("\n==================== AVAILABLE VEHICLES ====================");
        boolean found = false;
        for (Vehicle v : vehicles) {
            if (v.isAvailable()) {
                v.showDetails();
                System.out.println("---");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No vehicles available at the moment!");
        }
        System.out.println("===========================================================\n");
    }

    public Vehicle findVehicle(String id) {
        for (Vehicle v : vehicles) {
            if (v.getVehicleId().equals(id)) {
                return v;
            }
        }
        return null;
    }

    public void rentVehicle() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in the system!");
            return;
        }
        
        sc.nextLine();

        System.out.print("Enter Customer ID: ");
        String cid = sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        Customer customer = new Customer(cid, name, phone);

        System.out.print("Enter Vehicle ID to Rent: ");
        String vid = sc.nextLine();

        Vehicle v = findVehicle(vid);
        if (v == null) {
            System.out.println("✗ Vehicle ID not found!");
            return;
        }

        if (!v.isAvailable()) {
            System.out.println("✗ Vehicle is already rented!");
            return;
        }

        System.out.print("Enter Number of Days: ");
        int days = sc.nextInt();

        if (days <= 0) {
            System.out.println("✗ Days must be positive!");
            return;
        }

        v.setAvailability(false);

        Rental rental = new Rental(customer, v, days);
        rentedVehicles.add(rental);

        System.out.println("\n✓ Vehicle Rented Successfully!");
        rental.showRentalSummary();
    }

    public void returnVehicle() {
        if (rentedVehicles.isEmpty()) {
            System.out.println("No rented vehicles to return!");
            return;
        }
        
        sc.nextLine();
        System.out.print("Enter Vehicle ID to Return: ");
        String vid = sc.nextLine();

        for (Rental r : rentedVehicles) {
            if (r.getVehicleId().equals(vid)) {
                r.getVehicle().setAvailability(true);
                System.out.println("\n✓ Vehicle Returned Successfully!");
                System.out.println("Total Rental Cost: ₹" + String.format("%.2f", r.getTotalCost()) + "\n");
                rentedVehicles.remove(r);
                return;
            }
        }

        System.out.println("✗ Vehicle not found in rented list!");
    }
    
    public void viewRentalHistory() {
        System.out.println("\n==================== RENTAL HISTORY ====================");
        if (rentedVehicles.isEmpty()) {
            System.out.println("No active rentals at the moment!");
        } else {
            for (int i = 0; i < rentedVehicles.size(); i++) {
                System.out.println("\n--- Rental " + (i + 1) + " ---");
                rentedVehicles.get(i).showRentalSummary();
            }
        }
        System.out.println("===========================================================\n");
    }

    public static void main(String[] args) {
        VehicleRentalSystem system = new VehicleRentalSystem();
        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║      WELCOME TO VEHICLE RENTAL SYSTEM v1.0            ║");
        System.out.println("╚════════════════════════════════════════════════════════╝\n");

        do {
            System.out.println("\n═══════════════════════ MAIN MENU ═══════════════════════");
            System.out.println("1. Add Vehicle");
            System.out.println("2. View Available Vehicles");
            System.out.println("3. Rent Vehicle");
            System.out.println("4. Return Vehicle");
            System.out.println("5. View Rental History");
            System.out.println("6. Exit");
            System.out.println("═══════════════════════════════════════════════════════");
            System.out.print("Enter your choice (1-6): ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    system.addVehicle();
                    break;

                case 2:
                    system.showAvailableVehicles();
                    break;

                case 3:
                    system.rentVehicle();
                    break;

                case 4:
                    system.returnVehicle();
                    break;

                case 5:
                    system.viewRentalHistory();
                    break;

                case 6:
                    System.out.println("\n✓ Thank you for using Vehicle Rental System!");
                    System.out.println("Goodbye!\n");
                    break;

                default:
                    System.out.println("✗ Invalid choice. Please try again.");
            }

        } while (choice != 6);
        
        sc.close();
    }
}
