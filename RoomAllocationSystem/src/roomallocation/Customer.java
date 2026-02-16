package roomallocation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Scanner;

public class Customer {

    // Add Customer
    public static void addCustomer(Scanner sc) {
        try (Connection con = DbConnection.getConnection()) {

            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter CNIC (13 digits): ");
            String cnic = sc.nextLine();

            if(cnic.length() != 13){
                System.out.println("Invalid CNIC! Must be 13 digits.");
                return;
            }

            System.out.print("Enter Phone: ");
            String phone = sc.nextLine();

            String query = "INSERT INTO customer(id, name, cnic, phone) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);
            pst.setString(2, name);
            pst.setString(3, cnic);
            pst.setString(4, phone);
            pst.executeUpdate();

            System.out.println("Customer added successfully!");

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Error: Customer ID already exists!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Customers
    public static void viewCustomers() {
        try (Connection con = DbConnection.getConnection()) {
            String query = "SELECT * FROM customer";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            System.out.println("\nID | Name | CNIC | Phone");
            System.out.println("---------------------------");
            while(rs.next()){
                System.out.println(rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("cnic") + " | " +
                        rs.getString("phone"));
            }

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}