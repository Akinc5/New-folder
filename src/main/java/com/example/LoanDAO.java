package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LoanDAO {

    public static void addLoan(Loan loan) {
        String sql = "INSERT INTO loans (borrower_id, loan_product_id, principal_amount, interest_rate, loan_term, disbursement_date, status) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, loan.getBorrowerId());
            pstmt.setInt(2, loan.getLoanProductId());
            pstmt.setBigDecimal(3, loan.getPrincipalAmount());
            pstmt.setBigDecimal(4, loan.getInterestRate());
            pstmt.setInt(5, loan.getLoanTerm());
            pstmt.setDate(6, loan.getDisbursementDate());
            pstmt.setString(7, loan.getStatus());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void updateLoan(Loan loan) {
        String sql = "UPDATE loans SET borrower_id = ?, loan_product_id = ?, principal_amount = ?, interest_rate = ?, loan_term = ?, disbursement_date = ?, status = ? WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, loan.getBorrowerId());
            pstmt.setInt(2, loan.getLoanProductId());
            pstmt.setBigDecimal(3, loan.getPrincipalAmount());
            pstmt.setBigDecimal(4, loan.getInterestRate());
            pstmt.setInt(5, loan.getLoanTerm());
            pstmt.setDate(6, loan.getDisbursementDate());
            pstmt.setString(7, loan.getStatus());
            pstmt.setInt(8, loan.getId());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static Loan getLoanById(int id) {
        String sql = "SELECT * FROM loans WHERE id = ?";
        Loan loan = null;

        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            try (java.sql.ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    loan = new Loan(
                            rs.getInt("id"),
                            rs.getInt("borrower_id"),
                            rs.getInt("loan_product_id"),
                            rs.getBigDecimal("principal_amount"),
                            rs.getBigDecimal("interest_rate"),
                            rs.getInt("loan_term"),
                            rs.getDate("disbursement_date"),
                            rs.getString("status")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return loan;
    }

    public static void deleteLoan(int id) {
        String sql = "DELETE FROM loans WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static java.util.List<Loan> getAllLoans() {
        java.util.List<Loan> loans = new java.util.ArrayList<>();
        String sql = "SELECT * FROM loans";

        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             java.sql.ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Loan loan = new Loan(
                        rs.getInt("id"),
                        rs.getInt("borrower_id"),
                        rs.getInt("loan_product_id"),
                        rs.getBigDecimal("principal_amount"),
                        rs.getBigDecimal("interest_rate"),
                        rs.getInt("loan_term"),
                        rs.getDate("disbursement_date"),
                        rs.getString("status")
                );
                loans.add(loan);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return loans;
    }
}