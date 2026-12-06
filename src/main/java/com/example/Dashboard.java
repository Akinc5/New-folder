package com.example;

import javax.swing.*;

public class Dashboard extends JFrame {

    public Dashboard() {
        setTitle("Microfinance Dashboard");
        setSize(1024, 768);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane tabbedPane = new JTabbedPane();

        // Add tabs for different functionalities
        tabbedPane.addTab("Borrowers", new BorrowersPanel());
        tabbedPane.addTab("Loans", new LoansPanel());
        tabbedPane.addTab("Payments", new PaymentsPanel());
        tabbedPane.addTab("Reports", new ReportsPanel());

        add(tabbedPane);
    }
}
