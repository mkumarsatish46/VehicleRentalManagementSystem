
import java.util.Scanner;

import model.Car;
import model.Bike;
import model.Customer;

import service.RentalService;
import util.InputValidator;

import exception.CustomerNotFoundException;
import exception.VehicleNotFoundException;
import exception.VehicleNotAvailableException;
import exception.InvalidRentalDaysException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        RentalService service = RentalService.loadData();

        // Adding sample vehicles
if(service.isEmpty()) {
        service.addVehicle(
            new Car(101, "Hyundai i20", 1800, 5)
        );

        service.addVehicle(
            new Car(102, "Maruti Swift", 1500, 5)
        );

        service.addVehicle(
            new Bike(103, "Honda Activa", 300, "Scooter")
        );

        service.addVehicle(
            new Bike(104, "Royal Enfield", 700, "Sports")
        );

        // Adding sample customers

        service.addCustomer(
            new Customer(1, "Rahul", "9876543210")
        );

        service.addCustomer(
            new Customer(2, "Kumar", "9876543211")
        );
        }

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println(" VEHICLE RENTAL MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Add New Vehicle");
            System.out.println("2. Register New Customer");
            System.out.println("3. Display Vehicles");
            System.out.println("4. Display Customers");
            System.out.println("5. Rent Vehicle");
            System.out.println("6. Return Vehicle");
            System.out.println("7. Display Rental Records");
            System.out.println("8. Search Vehicle");
            System.out.println("9. Search Customer");
            System.out.println("10. Display Available Vehicles");
            System.out.println("11. Exit");
            

            choice = InputValidator.readInt(
                sc, "Enter your choice: "
            );

            switch (choice) {

                // ADD NEW VEHICLE

                case 1:

                    System.out.println("\n--- ADD NEW VEHICLE ---");

                    int vehicleId = InputValidator.readInt(
                        sc, "Enter Vehicle ID: "
                    );

                    System.out.print("Enter Vehicle Name: ");
                    String vehicleName = sc.nextLine();

                    System.out.println("1. Car");
                    System.out.println("2. Bike");

                    int type = InputValidator.readInt(
                        sc, "Select Vehicle Type: "
                    );

                    if (type != 1 && type != 2) {
                        System.out.println("Invalid vehicle type!");
                        break;
                    }

                    int rent = InputValidator.readInt(
                        sc, "Enter Rent Per Day: "
                    );

                    if (rent <= 0) {
                        System.out.println(
                            "Rent must be greater than zero!"
                        );
                        break;
                    }

                    if (type == 1) {

                        int seats = InputValidator.readInt(
                            sc, "Enter Seating Capacity: "
                        );

                        if (seats <= 0) {
                            System.out.println(
                                "Invalid seating capacity!"
                            );
                            break;
                        }

                        service.addVehicle(
                            new Car(
                                vehicleId,
                                vehicleName,
                                rent,
                                seats
                            )
                        );

                    } else {

                        System.out.print("Enter Bike Category: ");
                        String category = sc.nextLine();

                        service.addVehicle(
                            new Bike(
                                vehicleId,
                                vehicleName,
                                rent,
                                category
                            )
                        );
                    }

                    break;

                // REGISTER NEW CUSTOMER

                case 2:

                    System.out.println("\n--- CUSTOMER REGISTRATION ---");

                    int customerId = InputValidator.readInt(
                        sc, "Enter Customer ID: "
                    );

                    System.out.print("Enter Customer Name: ");
                    String customerName = sc.nextLine();
                    if (customerName.trim().isEmpty()) {

                        System.out.println("Customer name cannot be empty!");

                        break;
                    }

                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();

                    if (!phone.matches("\\d{10}")) {

                        System.out.println(
                            "Enter a valid 10-digit phone number!"
                        );

                        break;
                    }

                    service.addCustomer(
                        new Customer(
                            customerId,
                            customerName,
                            phone
                        )
                    );

                    break;

                // DISPLAY VEHICLES

                case 3:

                    service.displayVehicles();
                    break;

                // DISPLAY CUSTOMERS

                case 4:

                    service.displayCustomers();
                    break;

                // RENT VEHICLE

                case 5:

                    try {

                        int rentalId = InputValidator.readInt(
                            sc, "Enter Rental ID: "
                        );

                        int custId = InputValidator.readInt(
                            sc, "Enter Customer ID: "
                        );

                        int selectedVehicleId = InputValidator.readInt(
                            sc, "Enter Vehicle ID: "
                        );

                        int days = InputValidator.readInt(
                            sc, "Enter Rental Days: "
                        );

                        service.rentVehicle(
                            rentalId,
                            custId,
                            selectedVehicleId,
                            days
                        );

                    }

                    catch (CustomerNotFoundException |
                           VehicleNotFoundException |
                           VehicleNotAvailableException |
                           InvalidRentalDaysException e) {

                        System.out.println(
                            "ERROR: " + e.getMessage()
                        );
                    }

                    break;

                // RETURN VEHICLE

                case 6:

                    int returnId = InputValidator.readInt(
                        sc, "Enter Rental ID to return: "
                    );

                    service.returnVehicle(returnId);
                    break;

                // DISPLAY RENTAL RECORDS

                case 7:

                    service.displayRentals();
                    break;

case 8:

    int searchId = InputValidator.readInt(
        sc, "Enter Vehicle ID to search: "
    );

    service.searchVehicle(searchId);

    break;
case 9:

    int searchCustomerId = InputValidator.readInt(
        sc, "Enter Customer ID to search: "
    );

    service.searchCustomer(searchCustomerId);
    break;
    
case 10:

    service.displayAvailableVehicles();

    break;

                // EXIT

                case 11:

                    System.out.println(
                        "Thank you for using our application!"
                    );

                    break;

                default:

                    System.out.println(
                        "Invalid choice! Try again."
                    );
            }

        } while (choice != 10);

        sc.close();
    }
}
