// MADE BY TANISHA PCEA24CY054

import java.util.*;

class Vehicle {
    String id;
    String type;
    String model;
    double pricePerHour;
    boolean isAvailable = true;

    Vehicle(String id, String type, String model, double pricePerHour) {
        this.id = id;
        this.type = type;
        this.model = model;
        this.pricePerHour = pricePerHour;
    }

    @Override
    public String toString() {
        return "Vehicle ID: " + id + ", Type: " + type + ", Model: " + model +
                ", Price/Hr: " + pricePerHour + ", Available: " + isAvailable;
    }
}

class Customer {
    String id;
    String name;
    String phone;

    Customer(String id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }
}

class Booking {
    String bookingId;
    Customer customer;
    Vehicle vehicle;
    int hours;
    double totalCost;

    Booking(String bookingId, Customer customer, Vehicle vehicle, int hours) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.hours = hours;
        this.totalCost = hours * vehicle.pricePerHour;
    }

    void printInvoice() {
        System.out.println("\n---------------- Invoice ----------------");
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer: " + customer.name + " (" + customer.phone + ")");
        System.out.println("Vehicle: " + vehicle.model + " (" + vehicle.type + ")");
        System.out.println("Hours Rented: " + hours);
        System.out.println("Rate/hour: " + vehicle.pricePerHour);
        System.out.println("Total Cost: " + totalCost);
        System.out.println("------------------------------------------\n");
    }
}

public class VehicleRentalSystem {
    static Scanner sc = new Scanner(System.in);

    static ArrayList<Vehicle> vehicles = new ArrayList<>();
    static ArrayList<Customer> customers = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== Vehicle Rental Management System =====");
            System.out.println("1. Add Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. Register Customer");
            System.out.println("4. Book Vehicle");
            System.out.println("5. Show Vehicles");
            System.out.println("6. Show Invoices");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addVehicle(); break;
                case 2: removeVehicle(); break;
                case 3: registerCustomer(); break;
                case 4: bookVehicle(); break;
                case 5: showVehicles(); break;
                case 6: showInvoices(); break;
                case 0: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 0);
    }

    static void addVehicle() {
        System.out.print("Enter Vehicle ID: ");
        String id = sc.next();
        System.out.print("Enter Type (Car/Bike): ");
        String type = sc.next();
        System.out.print("Enter Model Name: ");
        String model = sc.next();
        System.out.print("Enter Price Per Hour: ");
        double price = sc.nextDouble();

        vehicles.add(new Vehicle(id, type, model, price));
        System.out.println("Vehicle added successfully!");
    }

    static void removeVehicle() {
        System.out.print("Enter Vehicle ID to remove: ");
        String id = sc.next();

        for (Vehicle v : vehicles) {
            if (v.id.equals(id)) {
                vehicles.remove(v);
                System.out.println("Vehicle removed!");
                return;
            }
        }

        System.out.println("Vehicle not found!");
    }

    static void registerCustomer() {
        System.out.print("Enter Customer ID: ");
        String id = sc.next();
        System.out.print("Enter Customer Name: ");
        String name = sc.next();
        System.out.print("Enter Phone Number: ");
        String phone = sc.next();

        customers.add(new Customer(id, name, phone));
        System.out.println("Customer registered successfully!");
    }

    static void bookVehicle() {
        System.out.print("Enter Customer ID: ");
        String cid = sc.next();

        Customer cust = null;
        for (Customer c : customers) {
            if (c.id.equals(cid)) {
                cust = c;
                break;
            }
        }

        if (cust == null) {
            System.out.println("Customer not found!");
            return;
        }

        System.out.print("Enter Vehicle ID to book: ");
        String vid = sc.next();

        Vehicle veh = null;
        for (Vehicle v : vehicles) {
            if (v.id.equals(vid) && v.isAvailable) {
                veh = v;
                break;
            }
        }

        if (veh == null) {
            System.out.println("Vehicle not available or not found!");
            return;
        }

        System.out.print("Enter number of hours: ");
        int hrs = sc.nextInt();

        String bookingId = "B" + (bookings.size() + 1);
        Booking b = new Booking(bookingId, cust, veh, hrs);
        bookings.add(b);

        veh.isAvailable = false;

        System.out.println("Booking successful!");
        b.printInvoice();
    }

    static void showVehicles() {
        System.out.println("\n----- Available Vehicles -----");
        for (Vehicle v : vehicles) {
            System.out.println(v);
        }
    }

    static void showInvoices() {
        System.out.println("\n----- Booking Invoices -----");
        for (Booking b : bookings) {
            b.printInvoice();
        }
    }
}
