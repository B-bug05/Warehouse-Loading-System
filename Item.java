package FLEBriones;

public class Item {
	String code;
	String name;
	int quantity = 0;
	
	Item(String code, String name, int quantity) {
		this.code = code;
		this.name = name;
		this.quantity = quantity;
	}
	
	@Override
	public String toString(){
		
		return code + " | " +  name + " | " + quantity;
	}
}
