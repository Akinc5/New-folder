package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BorrowerDAO {

    public static java.util.List<Borrower> getAllBorrowers() {
        java.util.List<Borrower> borrowers = new java.util.ArrayList<>();
        String sql = "SELECT * FROM borrowers";

        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             java.sql.ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Borrower borrower = new Borrower(
                        rs.getInt("id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("other_name"),
                        rs.getDate("dob"),
                        rs.getString("gender"),
                        rs.getString("address"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("business_type")
                );
                borrowers.add(borrower);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return borrowers;
    }

    public static void addBorrower(Borrower borrower) {
        String sql = "INSERT INTO borrowers (first_name, last_name, other_name, dob, gender, address, phone, email, business_type) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, borrower.getFirstName());
            pstmt.setString(2, borrower.getLastName());
            pstmt.setString(3, borrower.getOtherName());
            pstmt.setDate(4, borrower.getDob());
            pstmt.setString(5, borrower.getGender());
            pstmt.setString(6, borrower.getAddress());
            pstmt.setString(7, borrower.getPhone());
            pstmt.setString(8, borrower.getEmail());
            pstmt.setString(9, borrower.getBusinessType());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void updateBorrower(Borrower borrower) {
        String sql = "UPDATE borrowers SET first_name = ?, last_name = ?, other_name = ?, dob = ?, gender = ?, address = ?, phone = ?, email = ?, business_type = ? WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, borrower.getFirstName());
            pstmt.setString(2, borrower.getLastName());
            pstmt.setString(3, borrower.getOtherName());
            pstmt.setDate(4, borrower.getDob());
            pstmt.setString(5, borrower.getGender());
            pstmt.setString(6, borrower.getAddress());
            pstmt.setString(7, borrower.getPhone());
            pstmt.setString(8, borrower.getEmail());
            pstmt.setString(9, borrower.getBusinessType());
            pstmt.setInt(10, borrower.getId());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteBorrower(int id) {
        String sql = "DELETE FROM borrowers WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public static Borrower getBorrowerById(int id) {
        String sql = "SELECT * FROM borrowers WHERE id = ?";
        Borrower borrower = null;

        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            try (java.sql.ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    borrower = new Borrower(
                            rs.getInt("id"),
                            rs.getString("first_name"),
                            rs.getString("last_name"),
                            rs.getString("other_name"),
                            rs.getDate("dob"),
                            rs.getString("gender"),
                            rs.getString("address"),
                            rs.getString("phone"),
                            rs.getString("email"),
                            rs.getString("business_type")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return borrower;
    }
}