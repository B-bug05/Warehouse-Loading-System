package FLEBriones;

public class Truck {

	String plate;
	String driver;
	
	
	 Truck(String plate, String driver) {
		 this.plate = plate;
		 this.driver = driver;
	 }
	 @Override
	 public String toString() {
		 return plate + " | " + driver;
	 }

}
