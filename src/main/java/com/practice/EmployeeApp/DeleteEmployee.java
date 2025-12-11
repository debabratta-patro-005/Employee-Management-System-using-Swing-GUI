package com.practice.EmployeeApp;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class DeleteEmployee {

    private JFrame frame;
    private JTextField idField;
    private JButton btnDelete;
    private Employee currentRow; // holds fetched employee row

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    DeleteEmployee window = new DeleteEmployee();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the application.
     */
    public DeleteEmployee() {
        initialize();
    }

    // New constructor that accepts parent frame
    public DeleteEmployee(JFrame parent) {
        initialize();
        frame.getRootPane().putClientProperty("parentFrame", parent);
    }

    /**
     * Initialize the contents of the frame.
     */
    private void initialize() {
        frame = new JFrame();
        frame.setBounds(100, 100, 480, 220);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JLabel lblId = new JLabel("Employee ID:");
        lblId.setBounds(30, 30, 100, 20);
        frame.getContentPane().add(lblId);

        idField = new JTextField();
        idField.setBounds(140, 30, 180, 20);
        frame.getContentPane().add(idField);
        idField.setColumns(10);

        JButton btnCheck = new JButton("Check");
        btnCheck.setBounds(330, 30, 90, 20);
        frame.getContentPane().add(btnCheck);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(140, 100, 90, 25);
        btnDelete.setEnabled(false);
        frame.getContentPane().add(btnDelete);

        JButton btnBack = new JButton("Back");
        btnBack.setBounds(250, 100, 90, 25);
        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                Object parent = frame.getRootPane().getClientProperty("parentFrame");
                if (parent instanceof JFrame) {
                    ((JFrame) parent).setVisible(true);
                }
            }
        });
        frame.getContentPane().add(btnBack);

        // Check action: verify employee exists and show details
        btnCheck.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String idText = idField.getText().trim();
                if (idText.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter an Employee ID to check", "Validation", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int id;
                try {
                    id = Integer.parseInt(idText);
                } catch (NumberFormatException nfe) {
                    JOptionPane.showMessageDialog(frame, "Employee ID must be an integer", "Invalid input", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                EmployeeManagement emp = new EmployeeManagement();
                Employee found = emp.getEmployeeByIdObject(id);
                if (found == null) {
                    currentRow = null;
                    btnDelete.setEnabled(false);
                    JOptionPane.showMessageDialog(frame, "No employee found with ID " + id, "Not found", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
                currentRow = found;

                // Show found record and ask to confirm deletion
                String details = "Record found:\nID: " + currentRow.getId() + "\nName: " + currentRow.getName() + "\nEmail: " + currentRow.getEmail() + "\nPhone: " + currentRow.getPhone() + "\nSalary: " + currentRow.getSalary();
                int confirm = JOptionPane.showConfirmDialog(frame, details + "\n\nDo you want to delete this employee?", "Confirm delete", JOptionPane.YES_NO_OPTION);
                if (confirm != JOptionPane.YES_OPTION) {
                    // user cancelled; enable Delete button if they want manual delete later
                    btnDelete.setEnabled(true);
                    return;
                }

                // perform delete
                boolean ok = emp.deleteEmployeeById(id);
                if (ok) {
                    JOptionPane.showMessageDialog(frame, "Employee deleted successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                    // reset UI
                    currentRow = null;
                    idField.setText("");
                    btnDelete.setEnabled(false);
                } else {
                    JOptionPane.showMessageDialog(frame, "Failed to delete employee. Check ID.", "Error", JOptionPane.ERROR_MESSAGE);
                    // allow manual delete attempt
                    btnDelete.setEnabled(true);
                }
            }
        });

        // Delete action
        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (currentRow == null) {
                    JOptionPane.showMessageDialog(frame, "Please check and load an employee record first.", "No record", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int confirm = JOptionPane.showConfirmDialog(frame, "Are you sure you want to delete employee ID " + currentRow.getId() + "?", "Confirm delete", JOptionPane.YES_NO_OPTION);
                if (confirm != JOptionPane.YES_OPTION) return;
                int id = currentRow.getId();
                EmployeeManagement emp = new EmployeeManagement();
                boolean ok = emp.deleteEmployeeById(id);
                if (ok) {
                    JOptionPane.showMessageDialog(frame, "Employee deleted successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
                    // reset UI
                    currentRow = null;
                    idField.setText("");
                    btnDelete.setEnabled(false);
                } else {
                    JOptionPane.showMessageDialog(frame, "Failed to delete employee. Check ID.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    public JFrame getFrame() {
        return frame;
    }

}