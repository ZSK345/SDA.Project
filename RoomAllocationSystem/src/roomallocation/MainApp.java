package roomallocation;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Scanner loop ke bahar

        while(true){
            System.out.println("\n--- Room Allocation System ---");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Add Room");
            System.out.println("4. View Rooms");
            System.out.println("5. Allocate Room");
            System.out.println("6. View Allocations");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // leftover newline

            switch(choice){
                case 1: 
                    Customer.addCustomer(sc);  // Scanner pass
                    break;
                case 2: 
                    Customer.viewCustomers(); 
                    break;
                case 3: 
                    Room.addRoom(sc);          // Scanner pass
                    break;
                case 4: 
                    Room.viewRooms(); 
                    break;
                case 5: 
                    Allocation allocation = Allocation.getInstance();
                    allocation.allocateRoom(sc);  // Scanner pass
                    break;
                case 6: 
                    Allocation.viewAllocations(); 
                    break;
                case 7: 
                    System.out.println("Exiting System...");
                    sc.close();                // Scanner close at end
                    System.exit(0);
                    break;
                default: 
                    System.out.println("Invalid choice!");
            }
        }
    }
}