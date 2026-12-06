package com.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PaymentsPanel extends JPanel {
    private JTable paymentsTable;
    private DefaultTableModel tableModel;
    private JButton addButton;
    private PaymentDAO paymentDAO;

    public PaymentsPanel() {
        paymentDAO = new PaymentDAO();
        setLayout(new BorderLayout());

        // Create the table
        String[] columnNames = {"ID", "Loan ID", "Payment Date", "Amount"};
        tableModel = new DefaultTableModel(columnNames, 0);
        paymentsTable = new JTable(tableModel);
        add(new JScrollPane(paymentsTable), BorderLayout.CENTER);

        // Create the buttons
        JPanel buttonPanel = new JPanel();
        addButton = new JButton("Add Payment");
        buttonPanel.add(addButton);
        add(buttonPanel, BorderLayout.SOUTH);

        refreshTable();

        addButton.addActionListener(e -> {
            AddPaymentDialog dialog = new AddPaymentDialog((JFrame) SwingUtilities.getWindowAncestor(this));
            dialog.setVisible(true);
            refreshTable();
        });
    }

    public void refreshTable() {
        // Clear the table
        tableModel.setRowCount(0);

        // Get all payments from the database
        List<Payment> payments = paymentDAO.getAllPayments();

        // Add each payment to the table
        for (Payment payment : payments) {
            Object[] row = {
                    payment.getId(),
                    payment.getLoanId(),
                    payment.getPaymentDate(),
                    payment.getAmount()
            };
            tableModel.addRow(row);
        }
    }
}
