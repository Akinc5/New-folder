package com.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BorrowersPanel extends JPanel {
    private JTable borrowersTable;
    private DefaultTableModel tableModel;
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private BorrowerDAO borrowerDAO;

    public BorrowersPanel() {
        borrowerDAO = new BorrowerDAO();
        setLayout(new BorderLayout());

        // Create the table
        String[] columnNames = {"ID", "First Name", "Last Name", "Email", "Phone"};
        tableModel = new DefaultTableModel(columnNames, 0);
        borrowersTable = new JTable(tableModel);
        add(new JScrollPane(borrowersTable), BorderLayout.CENTER);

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
            AddBorrowerDialog dialog = new AddBorrowerDialog((JFrame) SwingUtilities.getWindowAncestor(this));
            dialog.setVisible(true);
            refreshTable();
        });
        editButton.addActionListener(e -> {
            int selectedRow = borrowersTable.getSelectedRow();
            if (selectedRow >= 0) {
                int borrowerId = (int) tableModel.getValueAt(selectedRow, 0);
                Borrower borrower = borrowerDAO.getBorrowerById(borrowerId);
                if (borrower != null) {
                    EditBorrowerDialog dialog = new EditBorrowerDialog((JFrame) SwingUtilities.getWindowAncestor(this), borrower);
                    dialog.setVisible(true);
                    refreshTable();
                }
            }
        });

        deleteButton.addActionListener(e -> {
            int selectedRow = borrowersTable.getSelectedRow();
            if (selectedRow >= 0) {
                int borrowerId = (int) tableModel.getValueAt(selectedRow, 0);
                int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this borrower?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    borrowerDAO.deleteBorrower(borrowerId);
                    refreshTable();
                }
            }
        });
    }

    public void refreshTable() {
        // Clear the table
        tableModel.setRowCount(0);

        // Get all borrowers from the database
        List<Borrower> borrowers = borrowerDAO.getAllBorrowers();

        // Add each borrower to the table
        for (Borrower borrower : borrowers) {
            Object[] row = {
                    borrower.getId(),
                    borrower.getFirstName(),
                    borrower.getLastName(),
                    borrower.getEmail(),
                    borrower.getPhone()
            };
            tableModel.addRow(row);
        }
    }
}
