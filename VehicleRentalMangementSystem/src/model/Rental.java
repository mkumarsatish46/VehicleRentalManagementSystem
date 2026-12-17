
package model;
import java.io.Serializable;

public class Rental implements Serializable {

    private int rentalId;
    private Customer customer;
    private Vehicle vehicle;
    private int numberOfDays;
    private double totalAmount;
    private boolean active;

    
    public Rental(int rentalId, Customer customer,
                  Vehicle vehicle, int numberOfDays) {

        this.rentalId = rentalId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.numberOfDays = numberOfDays;

        this.totalAmount =
                vehicle.getrentperDay() * numberOfDays;

        this.active = true;
    }

    
    public int getRentalId() {
        return rentalId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public int getNumberOfDays() {
        return numberOfDays;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public boolean isActive() {
        return active;
    }

    
    public void returnVehicle() {
        active = false;
        vehicle.setAvailable(true);
    }

    
    public void displayRental() {

        System.out.println("Rental ID: " + rentalId);
        System.out.println("Customer: "
                + customer.getCustomerName());

        System.out.println("Vehicle: "
                + vehicle.getvehicleName());

        System.out.println("Number of Days: "
                + numberOfDays);

        System.out.println("Total Amount: Rs."
                + totalAmount);

        System.out.println("Rental Active: " + active);
    }
}
