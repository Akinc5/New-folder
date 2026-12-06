package com.example;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class EditLoanDialog extends JDialog {

    private JComboBox<Borrower> borrowerComboBox;
    private JTextField loanProductIdField;
    private JTextField principalAmountField;
    private JTextField interestRateField;
    private JTextField loanTermField;
    private JTextField disbursementDateField;
    private JComboBox<String> statusComboBox;

    private Loan loan;

    public EditLoanDialog(JFrame parent, Loan loan) {
        super(parent, "Edit Loan", true);
        this.loan = loan;
        setSize(400, 400);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(8, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(new JLabel("Borrower:"));
        borrowerComboBox = new JComboBox<>();
        formPanel.add(borrowerComboBox);

        formPanel.add(new JLabel("Loan Product ID:"));
        loanProductIdField = new JTextField(String.valueOf(loan.getLoanProductId()));
        formPanel.add(loanProductIdField);

        formPanel.add(new JLabel("Principal Amount:"));
        principalAmountField = new JTextField(loan.getPrincipalAmount().toString());
        formPanel.add(principalAmountField);

        formPanel.add(new JLabel("Interest Rate (%):"));
        interestRateField = new JTextField(loan.getInterestRate().toString());
        formPanel.add(interestRateField);

        formPanel.add(new JLabel("Loan Term (Months):"));
        loanTermField = new JTextField(String.valueOf(loan.getLoanTerm()));
        formPanel.add(loanTermField);

        formPanel.add(new JLabel("Disbursement Date (YYYY-MM-DD):"));
        disbursementDateField = new JTextField(loan.getDisbursementDate().toString());
        formPanel.add(disbursementDateField);

        formPanel.add(new JLabel("Status:"));
        String[] statuses = {"active", "paid", "defaulted"};
        statusComboBox = new JComboBox<>(statuses);
        statusComboBox.setSelectedItem(loan.getStatus());
        formPanel.add(statusComboBox);

        add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        add(buttonPanel, BorderLayout.SOUTH);

        cancelButton.addActionListener(e -> dispose());

        saveButton.addActionListener(e -> {
            // Update the loan object
            loan.setBorrowerId(((Borrower) borrowerComboBox.getSelectedItem()).getId());
            loan.setLoanProductId(Integer.parseInt(loanProductIdField.getText()));
            loan.setPrincipalAmount(new BigDecimal(principalAmountField.getText()));
            loan.setInterestRate(new BigDecimal(interestRateField.getText()));
            loan.setLoanTerm(Integer.parseInt(loanTermField.getText()));
            loan.setDisbursementDate(java.sql.Date.valueOf(disbursementDateField.getText()));
            loan.setStatus((String) statusComboBox.getSelectedItem());

            // Update the loan in the database
            LoanDAO.updateLoan(loan);

            // Close the dialog
            dispose();
        });

        // Load borrowers into the combo box
        java.util.List<Borrower> borrowers = BorrowerDAO.getAllBorrowers();
        for (Borrower borrower : borrowers) {
            borrowerComboBox.addItem(borrower);
            if (borrower.getId() == loan.getBorrowerId()) {
                borrowerComboBox.setSelectedItem(borrower);
            }
        }
    }
}
