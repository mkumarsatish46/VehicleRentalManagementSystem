package model;

public class Bike extends Vehicle {
	private String bikeCategory;
	
	public Bike(int vehicleId, String vehicleName
			,double rentperDay,String bikeCategory){
	            	
		
		super(vehicleId,vehicleName,"Bike",rentperDay);
		this.bikeCategory = bikeCategory;
	             }
	public String getBikeCategory() {
		return bikeCategory;
	}
	
	@Override
	public void displayVehicle() {
		super.displayVehicle();
		
		System.out.println("Bike Category: "+bikeCategory);
	}

}
