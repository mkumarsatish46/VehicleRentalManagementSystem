package model;

public class Car extends Vehicle{
	
	private int seatingCapacity;
	
	public Car(int VehicleId, String vehicleName,
			double rentperDay , int seatingCapacity) {
		
		
		super(VehicleId, vehicleName,"Car", rentperDay);
		
		this.seatingCapacity = seatingCapacity;
	}
		  public int getSeatingCapacity() {
		        return seatingCapacity;
		    }

		    @Override
		    public void displayVehicle() {
		        super.displayVehicle();
		        System.out.println("Seating Capacity: " + seatingCapacity);
		
		}
	

}
