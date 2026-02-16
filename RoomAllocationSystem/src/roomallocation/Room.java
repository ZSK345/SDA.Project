package roomallocation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.Scanner;

public class Room {

    // Add Room
    public static void addRoom(Scanner sc) {
        try (Connection con = DbConnection.getConnection()) {

            System.out.print("Enter Room ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Room Number: ");
            String roomNumber = sc.nextLine();

            System.out.print("Enter Capacity: ");
            int capacity = sc.nextInt();
            sc.nextLine();

            String query = "INSERT INTO rooms(id, room_number, capacity) VALUES(?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);
            pst.setString(2, roomNumber);
            pst.setInt(3, capacity);
            pst.executeUpdate();

            System.out.println("Room added successfully!");

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Error: Room ID already exists!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Rooms
    public static void viewRooms() {
        try (Connection con = DbConnection.getConnection();
             Statement stmt = con.createStatement()) {

            String query = "SELECT * FROM rooms";
            ResultSet rs = stmt.executeQuery(query);

            System.out.println("\nID | Room Number | Capacity");
            System.out.println("---------------------------");
            while(rs.next()){
                System.out.println(rs.getInt("id") + " | " +
                        rs.getString("room_number") + " | " +
                        rs.getInt("capacity"));
            }

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}