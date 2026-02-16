package roomallocation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

// Strategy Pattern
interface AllocationStrategy {
    void applyStrategy();
}

class RegularAllocation implements AllocationStrategy {
    public void applyStrategy() {
        System.out.println("Regular Allocation Applied.");
    }
}

class PremiumAllocation implements AllocationStrategy {
    public void applyStrategy() {
        System.out.println("Premium Allocation Applied.");
    }
}

// Singleton Allocation Manager
public class Allocation {

    private static Allocation instance;
    private AllocationStrategy strategy;

    private Allocation() {}

    public static Allocation getInstance() {
        if(instance == null){
            instance = new Allocation();
        }
        return instance;
    }

    public void setStrategy(AllocationStrategy strategy){
        this.strategy = strategy;
    }

    // Allocate Room
    public void allocateRoom(Scanner sc) {
        try {
            System.out.print("Enter Customer ID: ");
            int customerId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Room ID: ");
            int roomId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Customer CNIC (13 digits): ");
            String cnic = sc.nextLine();

            if(cnic.length() != 13){
                System.out.println("Invalid CNIC! Must be 13 digits.");
                return;
            }

            System.out.println("Select Allocation Type:");
            System.out.println("1. Regular");
            System.out.println("2. Premium");
            int type = sc.nextInt();
            sc.nextLine();

            if(type == 1){
                this.setStrategy(new RegularAllocation());
            } else {
                this.setStrategy(new PremiumAllocation());
            }

            Connection con = DbConnection.getConnection();

            // Check if room exists
            String roomQuery = "SELECT * FROM rooms WHERE id=?";
            PreparedStatement roomStmt = con.prepareStatement(roomQuery);
            roomStmt.setInt(1, roomId);
            ResultSet roomRs = roomStmt.executeQuery();

            if(!roomRs.next()){
                System.out.println("Room not found!");
                return;
            }

            // Check if room already allocated
            String allocCheck = "SELECT * FROM allocations WHERE room_id=?";
            PreparedStatement psCheck = con.prepareStatement(allocCheck);
            psCheck.setInt(1, roomId);
            ResultSet rsCheck = psCheck.executeQuery();

            if(rsCheck.next()){
                System.out.println("Room already allocated!");
                return;
            }

            // Insert allocation
            String insertAlloc = "INSERT INTO allocations(customer_id, room_id) VALUES (?, ?)";
            PreparedStatement psAlloc = con.prepareStatement(insertAlloc);
            psAlloc.setInt(1, customerId);
            psAlloc.setInt(2, roomId);
            psAlloc.executeUpdate();

            // Apply Strategy
            this.strategy.applyStrategy();

            // Payment Adapter
            PaymentAdapter payment = new PaymentAdapter();
            payment.pay(5000);

            System.out.println("Room Allocated Successfully!");

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    // View Allocations
    public static void viewAllocations() {
        try {
            Connection con = DbConnection.getConnection();
            String query = "SELECT * FROM allocations";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- All Allocations ---");
            while(rs.next()){
                System.out.println("Allocation ID: " + rs.getInt("allocation_id")
                        + " | Customer ID: " + rs.getInt("customer_id")
                        + " | Room ID: " + rs.getInt("room_id"));
            }

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}