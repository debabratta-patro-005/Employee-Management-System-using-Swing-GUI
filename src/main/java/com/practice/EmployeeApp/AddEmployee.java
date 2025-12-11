package com.practice.EmployeeApp;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.BorderFactory;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AddEmployee {

	private JFrame frame;
	private JTextField idField;
	private JTextField nameField;
	private JTextField emailField;
	private JTextField phoneField;
	private JTextField salaryField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddEmployee window = new AddEmployee();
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
	public AddEmployee() {
		initialize();
	}

	// New constructor accepting parent frame so we can return to it
	public AddEmployee(JFrame parent) {
		initialize();
		frame.getRootPane().putClientProperty("parentFrame", parent);
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame("Add Employee");
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setMinimumSize(new Dimension(420, 300));
		frame.getContentPane().setLayout(new BorderLayout(8,8));

		JPanel form = new JPanel(new GridLayout(5,2,10,10));
		form.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));

		form.add(new JLabel("ID:"));
		idField = new JTextField();
		form.add(idField);

		form.add(new JLabel("Name:"));
		nameField = new JTextField();
		form.add(nameField);

		form.add(new JLabel("Email:"));
		emailField = new JTextField();
		form.add(emailField);

		form.add(new JLabel("Phone:"));
		phoneField = new JTextField();
		form.add(phoneField);

		form.add(new JLabel("Salary:"));
		salaryField = new JTextField();
		form.add(salaryField);

		frame.getContentPane().add(form, BorderLayout.CENTER);

		JPanel buttons = new JPanel();
		JButton btnAdd = new JButton("Add");
		buttons.add(btnAdd);
		JButton btnBack = new JButton("Back");
		buttons.add(btnBack);
		frame.getContentPane().add(buttons, BorderLayout.SOUTH);

		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String idText = idField.getText().trim();
				String name = nameField.getText().trim();
				String email = emailField.getText().trim();
				String phone = phoneField.getText().trim();
				String salaryText = salaryField.getText().trim();

				if (idText.isEmpty() || name.isEmpty() || email.isEmpty() || phone.isEmpty() || salaryText.isEmpty()) {
					JOptionPane.showMessageDialog(frame, "All fields are required", "Validation", JOptionPane.WARNING_MESSAGE);
					return;
				}

				int id;
				double salary;
				try {
					id = Integer.parseInt(idText);
				} catch (NumberFormatException nfe) {
					JOptionPane.showMessageDialog(frame, "ID must be an integer", "Invalid input", JOptionPane.ERROR_MESSAGE);
					return;
				}
				try {
					salary = Double.parseDouble(salaryText);
				} catch (NumberFormatException nfe) {
					JOptionPane.showMessageDialog(frame, "Salary must be a number", "Invalid input", JOptionPane.ERROR_MESSAGE);
					return;
				}

				EmployeeManagement empMgmt = new EmployeeManagement();
				boolean ok = empMgmt.addEmployee(new Employee(id, name, email, phone, salary));
				if (ok) {
					JOptionPane.showMessageDialog(frame, "Employee added successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
					idField.setText(""); nameField.setText(""); emailField.setText(""); phoneField.setText(""); salaryField.setText("");
				} else {
					JOptionPane.showMessageDialog(frame, "Failed to add employee. Check console for details.", "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		btnBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frame.dispose();
				Object parent = frame.getRootPane().getClientProperty("parentFrame");
				if (parent instanceof JFrame) ((JFrame) parent).setVisible(true);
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