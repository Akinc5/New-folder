package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PaymentDAO {

    public static void addPayment(Payment payment) {
        String sql = "INSERT INTO payments (loan_id, payment_date, amount) VALUES (?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, payment.getLoanId());
            pstmt.setDate(2, payment.getPaymentDate());
            pstmt.setBigDecimal(3, payment.getAmount());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }    public static java.util.List<Payment> getAllPayments() {
        java.util.List<Payment> payments = new java.util.ArrayList<>();
        String sql = "SELECT * FROM payments";

        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             java.sql.ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Payment payment = new Payment(
                        rs.getInt("id"),
                        rs.getInt("loan_id"),
                        rs.getDate("payment_date"),
                        rs.getBigDecimal("amount")
                );
                payments.add(payment);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return payments;
    }
}
