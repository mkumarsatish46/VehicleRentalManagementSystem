package service;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import model.Vehicle;
import model.Car;
import model.Bike;
import model.Customer;
import model.Rental;
import exception.VehicleNotAvailableException;
import exception.CustomerNotFoundException;
import exception.VehicleNotFoundException;
import exception.InvalidRentalDaysException;
import java.io.Serializable;
public class RentalService implements Serializable {
	    private static final long serialVersionUID = 1L;
           private ArrayList<Customer> customers = new ArrayList<>();
           private HashMap<Integer,Vehicle> vehicles = new HashMap<>();
           private ArrayList<Rental> rentals = new ArrayList<>();
           private HashSet<Integer> vehicleIds = new HashSet<>();

public void addVehicle(Vehicle vehicle) {

    // Check duplicate vehicle ID
    if (!vehicleIds.add(vehicle.getVehicleId())) {

        System.out.println("Error: Vehicle ID already exists!");

        return;
    }

    vehicles.put(vehicle.getVehicleId(), vehicle);
    saveData();
    System.out.println("Vehicle added successfully!");
}

           public void addCusotmer(Customer customer) {
        	   customers.add(customer);
        	   saveData();
        	   System.out.println("Customer registered successfully!");
           }
           
           public void displayVehicles() {
        	   if(vehicles.isEmpty()) {
        		   System.out.println("No vehicles available.");
        		   return;
        	   }
        	   for(Vehicle vehicle : vehicles.values()) {
        		   vehicle.displayVehicle();
        		   System.out.println("-------------------");
        	   }
           }
           
           public void displayCustomers() {
        	   for(Customer customer : customers) {
        		   customer.displayCustomer();
        		   System.out.println("----------------");
        	   }
           }

public void rentVehicle(int rentalId, int customerId,
                        int vehicleId, int days)
        throws CustomerNotFoundException,
               VehicleNotFoundException,
               VehicleNotAvailableException,
               InvalidRentalDaysException {

	
	
	
	
	for (Rental existingRental : rentals) {

	    if (existingRental.getRentalId() == rentalId) {

	        System.out.println("Error: Rental ID already exists!");

	        return;
	    }
	}
    Customer selectedCustomer = null;

    // Find customer
    for (Customer customer : customers) {

        if (customer.getCustomerId() == customerId) {
            selectedCustomer = customer;
            break;
        }
    }

    if (selectedCustomer == null) {
        throw new CustomerNotFoundException(
                "Customer ID does not exist!");
    }

    // Find vehicle
    Vehicle selectedVehicle = vehicles.get(vehicleId);

    if (selectedVehicle == null) {
        throw new VehicleNotFoundException(
                "Vehicle ID does not exist!");
    }

    // Check availability
    if (!selectedVehicle.isAvailable()) {
        throw new VehicleNotAvailableException(
                "Vehicle is already rented!");
    }

    // Validate rental days
    if (days <= 0) {
        throw new InvalidRentalDaysException(
                "Rental days must be greater than zero!");
    }

    // Create rental
    Rental rental = new Rental(
            rentalId,
            selectedCustomer,
            selectedVehicle,
            days
    );

    selectedVehicle.setAvailable(false);

    rentals.add(rental);
    saveData();
    
    System.out.println("Vehicle rented successfully!");

    rental.displayRental();
}

           
           public void displayRentals() {
        	   if(rentals.isEmpty()) {
        		   System.out.println("No rental records Found.");
        		   return;
        	   }
        	   
        	   for(Rental rental : rentals) {
        		   rental.displayRental();
        		   System.out.println("------------");
        	   }
           }
        // Add customer

public void addCustomer(Customer customer) {

    // Check duplicate customer ID

    for (Customer existingCustomer : customers) {

        if (existingCustomer.getCustomerId()
                == customer.getCustomerId()) {

            System.out.println(
                "Error: Customer ID already exists!"
            );

            return;
        }
    }

    customers.add(customer);
    saveData();

    System.out.println("Customer registered successfully!");
}
           
           public void returnVehicle(int rentalId) {
        	   for(Rental rental : rentals) {
        		   if(rental.getRentalId() == rentalId && rental.isActive()) {
        			   rental.returnVehicle();
        			   saveData();
        			   System.out.println("Vehicle returned successfully!");
        			   return;
        		   }
        	   }
        	   System.out.println("Active rental not found!");
           }

public void searchVehicle(int vehicleId) {

    Vehicle vehicle = vehicles.get(vehicleId);

    if (vehicle == null) {

        System.out.println("Vehicle not found!");

        return;
    }

    System.out.println("\n--- VEHICLE DETAILS ---");

    vehicle.displayVehicle();
}


public void searchCustomer(int customerId) {

    for (Customer customer : customers) {

        if (customer.getCustomerId() == customerId) {

            System.out.println("\n--- CUSTOMER DETAILS ---");

            customer.displayCustomer();

            return;
        }
    }

    System.out.println("Customer not found!");
}


public void displayAvailableVehicles() {

    boolean found = false;

    System.out.println("\n--- AVAILABLE VEHICLES ---");

    for (Vehicle vehicle : vehicles.values()) {

        if (vehicle.isAvailable()) {

            vehicle.displayVehicle();

            System.out.println("----------------------");

            found = true;
        }
    }

    if (!found) {
        System.out.println("No vehicles are currently available!");
    }
}

//Save application data
public void saveData() {

 try (ObjectOutputStream out =
         new ObjectOutputStream(
             new FileOutputStream("rentalData.ser"))) {

     out.writeObject(this);

     System.out.println("Data saved successfully!");

 } catch (IOException e) {

     System.out.println("Error saving data: " + e.getMessage());
 }
}

//Load application data
public static RentalService loadData() {

 try (ObjectInputStream in =
         new ObjectInputStream(
             new FileInputStream("rentalData.ser"))) {

     return (RentalService) in.readObject();

 } catch (IOException | ClassNotFoundException e) {

     System.out.println("Starting with new application data.");

     return new RentalService();
 }
}

//Check whether sample data is needed
public boolean isEmpty() {

 return vehicles.isEmpty() && customers.isEmpty();
}



} 
