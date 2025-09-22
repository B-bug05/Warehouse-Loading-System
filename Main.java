package FLEBriones;
import java.util.*;
public class Main {
	static Scanner sc = new Scanner(System.in);
	
	static ArrayDeque<Item> warehouseStack = new ArrayDeque<>();
	static ArrayDeque<Truck> truckQueue = new ArrayDeque<>();
	public static void main(String[] args) {
		int choice = 0;
		do {
			System.out.println("=== Warehouse Loading System ===");
			System.out.println("[1] Store item");
			System.out.println("[2] View warehouse stack");
			System.out.println("[3] Register arriving truck");
			System.out.println("[4] View waiting trucks");
			System.out.println("[5] Load next truck");
			System.out.println("[0] Exit");
			
			choice = sc.nextInt();
			
			switch(choice) {
			case 1:
				storeitem();
				break;
			case 2:
				viewWarehouse();
				break;
			case 3:
				registerTruck();
				break;
			case 4:
				viewTruck();
				break;
			case 5:
				loadTruck();
				break;
			case 0:
				System.out.println("Exiting Program...");
				System.exit(0);
				break;
			default:
				System.out.println("Invalid choice, Try again");
			}
			
			
		}while(choice !=0);

	}
	private static void storeitem() {
		sc.nextLine();
		System.out.print("Enter item code: ");
		String code = sc.nextLine();
		System.out.print("Enter item name: ");
		String name = sc.nextLine();
		System.out.print("Enter item quantity: ");
		int quantity = sc.nextInt();
		
		Item item = new Item(code,name,quantity);
		warehouseStack.push(item);
		System.out.println(item + " Stored in the warehouse.");
		
	}
	private static void viewWarehouse() {
		if(warehouseStack.isEmpty()) {
			System.out.println("\nNo Item is stored.");
			return;
		}
		System.out.println("TOP ->");
		for(Item i:warehouseStack) {
			System.out.println(i);
		}
		System.out.println("<- Bottom");
		
	}
	private static void registerTruck() {
		sc.nextLine();
		System.out.print("Truck plate: ");
		String plate = sc.nextLine();
		System.out.print("Truck driver name: ");
		String driver = sc.nextLine();
		
		Truck truck = new Truck(plate,driver);
		truckQueue.offer(truck);
		System.out.println(truck + " Registered");
		
	}
	private static void viewTruck() {
		if(truckQueue.isEmpty()) {
			System.out.println("\nNo truck is registered.");
			return;
		}
		System.out.println("FRONT ->");
		for(Truck t:truckQueue) {
			System.out.println(t);
		}
		System.out.println("<- REAR");
		
		
	}
	private static void loadTruck() {
		if(warehouseStack.isEmpty()) {
			System.out.println("No item to load.");
			return;
		}
		if(truckQueue.isEmpty()) {
			System.out.println("No truck available");
			return;
		}
	
		Item i = warehouseStack.pop();
		Truck t = truckQueue.poll();
		
		System.out.println("The item " + i + "is loaded to " + t);
		System.out.println("Remaining Item: " + warehouseStack.size());
		System.out.println("Remaining truck: " + truckQueue.size());
		
	}

}
