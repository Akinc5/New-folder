package com.example;

import javax.swing.*;
import java.awt.*;

public class EditBorrowerDialog extends JDialog {

    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField otherNameField;
    private JTextField dobField;
    private JComboBox<String> genderComboBox;
    private JTextField addressField;
    private JTextField phoneField;
    private JTextField emailField;
    private JTextField businessTypeField;

    private Borrower borrower;

    public EditBorrowerDialog(JFrame parent, Borrower borrower) {
        super(parent, "Edit Borrower", true);
        this.borrower = borrower;
        setSize(400, 500);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(10, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(new JLabel("First Name:"));
        firstNameField = new JTextField(borrower.getFirstName());
        formPanel.add(firstNameField);

        formPanel.add(new JLabel("Last Name:"));
        lastNameField = new JTextField(borrower.getLastName());
        formPanel.add(lastNameField);

        formPanel.add(new JLabel("Other Name:"));
        otherNameField = new JTextField(borrower.getOtherName());
        formPanel.add(otherNameField);

        formPanel.add(new JLabel("Date of Birth (YYYY-MM-DD):"));
        dobField = new JTextField(borrower.getDob().toString());
        formPanel.add(dobField);

        formPanel.add(new JLabel("Gender:"));
        String[] genders = {"Male", "Female"};
        genderComboBox = new JComboBox<>(genders);
        genderComboBox.setSelectedItem(borrower.getGender());
        formPanel.add(genderComboBox);

        formPanel.add(new JLabel("Address:"));
        addressField = new JTextField(borrower.getAddress());
        formPanel.add(addressField);

        formPanel.add(new JLabel("Phone:"));
        phoneField = new JTextField(borrower.getPhone());
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Email:"));
        emailField = new JTextField(borrower.getEmail());
        formPanel.add(emailField);

        formPanel.add(new JLabel("Business Type:"));
        businessTypeField = new JTextField(borrower.getBusinessType());
        formPanel.add(businessTypeField);

        add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton saveButton = new JButton("Save");
        JButton cancelButton = new JButton("Cancel");
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);
        add(buttonPanel, BorderLayout.SOUTH);

        cancelButton.addActionListener(e -> dispose());

        saveButton.addActionListener(e -> {
            // Update the borrower object
            borrower.setFirstName(firstNameField.getText());
            borrower.setLastName(lastNameField.getText());
            borrower.setOtherName(otherNameField.getText());
            borrower.setDob(java.sql.Date.valueOf(dobField.getText()));
            borrower.setGender((String) genderComboBox.getSelectedItem());
            borrower.setAddress(addressField.getText());
            borrower.setPhone(phoneField.getText());
            borrower.setEmail(emailField.getText());
            borrower.setBusinessType(businessTypeField.getText());

            // Update the borrower in the database
            BorrowerDAO.updateBorrower(borrower);

            // Close the dialog
            dispose();
        });
    }
}
