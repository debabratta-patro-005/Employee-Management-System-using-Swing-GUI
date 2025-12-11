package com.practice.EmployeeApp;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;
import javax.swing.BorderFactory;
import java.awt.Dimension;

public class GetEmployeeDetails {

    private JFrame frame;
    private JTable table;
    private DefaultTableModel tableModel;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    GetEmployeeDetails window = new GetEmployeeDetails();
                    window.getFrame().setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the application.
     */
    public GetEmployeeDetails() {
        initialize();
    }

    // New constructor accepting parent frame so we can return to it
    public GetEmployeeDetails(JFrame parent) {
        initialize();
        // remember parent by storing it as client property on frame
        frame.getRootPane().putClientProperty("parentFrame", parent);
    }

    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {
        frame = new JFrame("Employees");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setMinimumSize(new Dimension(600, 400));
        frame.getContentPane().setLayout(new BorderLayout(8, 8));

        // Top panel with buttons
        JPanel top = new JPanel();
        top.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JButton btnShow = new JButton("Show Employees");
        top.add(btnShow);

        JButton btnBack = new JButton("Back");
        top.add(btnBack);

        frame.getContentPane().add(top, BorderLayout.NORTH);

        // Table
        tableModel = new DefaultTableModel();
        tableModel.setColumnIdentifiers(new Object[] { "ID", "Name", "Email", "Phone", "Salary" });
        table = new JTable(tableModel);
        table.setFillsViewportHeight(true);
        JScrollPane scrollPane = new JScrollPane(table);
        frame.getContentPane().add(scrollPane, BorderLayout.CENTER);

        // Actions
        btnBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                Object parent = frame.getRootPane().getClientProperty("parentFrame");
                if (parent instanceof JFrame) {
                    ((JFrame) parent).setVisible(true);
                }
            }
        });

        btnShow.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tableModel.setRowCount(0);
                try {
                    EmployeeManagement emp = new EmployeeManagement();
                    List<Employee> rows = emp.getAllEmployees();
                    if (rows.isEmpty()) {
                        JOptionPane.showMessageDialog(frame, "No employee records found.", "Info", JOptionPane.INFORMATION_MESSAGE);
                        return;
                    }
                    for (Employee r : rows) {
                        tableModel.addRow(new Object[] { r.getId(), r.getName(), r.getEmail(), r.getPhone(), r.getSalary() });
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(frame, "Error reading employees: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    public JFrame getFrame() {
        return frame;
    }

    public void setFrame(JFrame frame) {
        this.frame = frame;
    }
}