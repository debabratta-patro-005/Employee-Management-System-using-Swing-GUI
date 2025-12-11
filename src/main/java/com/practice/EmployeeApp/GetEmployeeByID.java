package com.practice.EmployeeApp;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class GetEmployeeByID {

	private JFrame frame;
	private JTextField empID;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GetEmployeeByID window = new GetEmployeeByID();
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
	public GetEmployeeByID() {
		initialize();
	}

	/**
	 * New constructor that accepts a parent frame, so we can show it when Back is pressed.
	 */
	public GetEmployeeByID(JFrame parent) {
		initialize();
		frame.getRootPane().putClientProperty("parentFrame", parent);
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		// We'll display results in a table instead of a single label
		javax.swing.table.DefaultTableModel tableModel = new javax.swing.table.DefaultTableModel();
		tableModel.setColumnIdentifiers(new Object[] { "ID", "Name", "Email", "Phone", "Salary" });
		javax.swing.JTable resultTable = new javax.swing.JTable(tableModel);
		javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(resultTable);
		scrollPane.setBounds(10, 87, 416, 120);
		frame.getContentPane().add(scrollPane);
		
		// New Back button to return to the main page
        JButton btnBack = new JButton("Back");
        btnBack.setBounds(10, 220, 80, 30);
        frame.getContentPane().add(btnBack);

        // Action: when Back pressed, close this window and show parent if provided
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
		empID = new JTextField();
		empID.setBounds(10, 39, 96, 18);
		frame.getContentPane().add(empID);
		empID.setColumns(10); 		
		
		JButton search = new JButton("search");
		search.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Validate input
				String text = empID.getText().trim();
				if (text.isEmpty()) {
					javax.swing.JOptionPane.showMessageDialog(frame, "Please enter an employee ID", "Input required", javax.swing.JOptionPane.WARNING_MESSAGE);
					return;
				}
				int id;
				try {
					id = Integer.parseInt(text);
				} catch (NumberFormatException nfe) {
					javax.swing.JOptionPane.showMessageDialog(frame, "Employee ID must be a number", "Invalid input", javax.swing.JOptionPane.ERROR_MESSAGE);
					return;
				}

				EmployeeManagement emp = new EmployeeManagement();
				// clear existing rows
				tableModel.setRowCount(0);
				Employee found = emp.getEmployeeByIdObject(id);
				if (found == null) {
					javax.swing.JOptionPane.showMessageDialog(frame, "No employee found with ID " + id, "Not found", javax.swing.JOptionPane.INFORMATION_MESSAGE);
				} else {
					tableModel.addRow(new Object[] { found.getId(), found.getName(), found.getEmail(), found.getPhone(), found.getSalary() });
				}
			}
		});
		search.setBounds(152, 38, 84, 20);
		frame.getContentPane().add(search);
		
		
	}

	public void setVisible(boolean b) {
		frame.setVisible(b);
	}

	public JFrame getFrame() {
		return frame;
	}
	
	public void setFrame(JFrame frame) {
		this.frame = frame;
	}
}