package com.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class LoansPanel extends JPanel {
    private JTable loansTable;
    private DefaultTableModel tableModel;
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private LoanDAO loanDAO;

    public LoansPanel() {
        loanDAO = new LoanDAO();
        setLayout(new BorderLayout());

        // Create the table
        String[] columnNames = {"ID", "Borrower ID", "Principal Amount", "Interest Rate", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0);
        loansTable = new JTable(tableModel);
        add(new JScrollPane(loansTable), BorderLayout.CENTER);

        // Create the buttons
        JPanel buttonPanel = new JPanel();
        addButton = new JButton("Add");
        editButton = new JButton("Edit");
        deleteButton = new JButton("Delete");

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        add(buttonPanel, BorderLayout.SOUTH);

        refreshTable();

        addButton.addActionListener(e -> {
            AddLoanDialog dialog = new AddLoanDialog((JFrame) SwingUtilities.getWindowAncestor(this));
            dialog.setVisible(true);
            refreshTable();
        });
        editButton.addActionListener(e -> {
            int selectedRow = loansTable.getSelectedRow();
            if (selectedRow >= 0) {
                int loanId = (int) tableModel.getValueAt(selectedRow, 0);
                Loan loan = loanDAO.getLoanById(loanId);
                if (loan != null) {
                    EditLoanDialog dialog = new EditLoanDialog((JFrame) SwingUtilities.getWindowAncestor(this), loan);
                    dialog.setVisible(true);
                    refreshTable();
                }
            }
        });

        deleteButton.addActionListener(e -> {
            int selectedRow = loansTable.getSelectedRow();
            if (selectedRow >= 0) {
                int loanId = (int) tableModel.getValueAt(selectedRow, 0);
                int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this loan?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    loanDAO.deleteLoan(loanId);
                    refreshTable();
                }
            }
        });
    }

    public void refreshTable() {
        // Clear the table
        tableModel.setRowCount(0);

        // Get all loans from the database
        List<Loan> loans = loanDAO.getAllLoans();

        // Add each loan to the table
        for (Loan loan : loans) {
            Object[] row = {
                    loan.getId(),
                    loan.getBorrowerId(),
                    loan.getPrincipalAmount(),
                    loan.getInterestRate(),
                    loan.getStatus()
            };
            tableModel.addRow(row);
        }
    }
}
