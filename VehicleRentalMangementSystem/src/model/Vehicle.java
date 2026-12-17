package model;
import java.io.Serializable;
public class Vehicle  implements Serializable{

	private int VehicleId;
	private String vehicleName;
	private String vehicleType;
	private double rentperDay;
	private boolean Available;
	
	public Vehicle(int VehicleId, String vehicleName, String vehicleType,
			double rentperDay) {
		this.VehicleId = VehicleId;
		this.vehicleName = vehicleName;
		this.vehicleType = vehicleType;
		this.rentperDay = rentperDay;
		this.Available = true;
		
	}
	public int getVehicleId() {
		return VehicleId;
	}

	public String getvehicleName() {
		return vehicleName;
	}
	
	public String getvehicleType() {
		return vehicleType;
	}
	
	public double getrentperDay() {
        return rentperDay;
	}
	
	public boolean isAvailable() {
		return Available;
	}
	
	public void setAvailable(boolean available) {
		this.Available = Available;
	}
	
	public void displayVehicle() {
		System.out.println("Vehicle ID: "+ VehicleId);
		System.out.println("Vehicle Name: "+ vehicleName);
		System.out.println("Vehicle Type "+ vehicleType);
		System.out.println("Rent Per Day: Rs. "+ rentperDay);
		System.out.println("Availble "+ Available);
		
		
	}
}
