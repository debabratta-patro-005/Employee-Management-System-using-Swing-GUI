package com.practice.EmployeeApp;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class UpdateEmployee {

	private JFrame frame;
	private JTextField idField;
	private JComboBox<String> fieldCombo;
	private JTextField newValueField;
	private JButton btnUpdate;
	private Employee currentRow; // holds the fetched employee row (ID, name, email, phone, salary)

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UpdateEmployee window = new UpdateEmployee();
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
	public UpdateEmployee() {
		initialize();
	}

	// New constructor accepting parent frame
	public UpdateEmployee(JFrame parent) {
		initialize();
		frame.getRootPane().putClientProperty("parentFrame", parent);
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 480, 260);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.getContentPane().setLayout(null);

		JLabel lblId = new JLabel("Employee ID:");
		lblId.setBounds(30, 30, 100, 20);
		frame.getContentPane().add(lblId);

		idField = new JTextField();
		idField.setBounds(140, 30, 180, 20);
		frame.getContentPane().add(idField);
		idField.setColumns(10);

		// Check button to verify if the ID exists
		JButton btnCheck = new JButton("Check");
		btnCheck.setBounds(330, 30, 90, 20);
		frame.getContentPane().add(btnCheck);

		JLabel lblField = new JLabel("Field to update:");
		lblField.setBounds(30, 70, 100, 20);
		frame.getContentPane().add(lblField);

		fieldCombo = new JComboBox<>(new String[] { "Name", "Email", "Phone" });
		fieldCombo.setBounds(140, 70, 200, 22);
		frame.getContentPane().add(fieldCombo);
		fieldCombo.setEnabled(false); // disabled until an ID is checked

		JLabel lblNewValue = new JLabel("New value:");
		lblNewValue.setBounds(30, 110, 100, 20);
		frame.getContentPane().add(lblNewValue);

		newValueField = new JTextField();
		newValueField.setBounds(140, 110, 200, 20);
		frame.getContentPane().add(newValueField);
		newValueField.setColumns(10);
		newValueField.setEnabled(false); // disabled until an ID is checked

		btnUpdate = new JButton("Update");
		btnUpdate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Ensure a record has been loaded
				if (currentRow == null) {
					JOptionPane.showMessageDialog(frame, "Please check and load an employee record first.", "No record", JOptionPane.WARNING_MESSAGE);
					return;
				}
				String idText = idField.getText().trim();
				String newVal = newValueField.getText().trim();
				if (idText.isEmpty() || newVal.isEmpty()) {
					JOptionPane.showMessageDialog(frame, "Please provide Employee ID and new value", "Validation", JOptionPane.WARNING_MESSAGE);
					return;
				}
				int id;
				try {
					id = Integer.parseInt(idText);
				} catch (NumberFormatException nfe) {
					JOptionPane.showMessageDialog(frame, "Employee ID must be an integer", "Invalid input", JOptionPane.ERROR_MESSAGE);
					return;
				}
				String selected = ((String) fieldCombo.getSelectedItem()).toLowerCase();
				EmployeeManagement emp = new EmployeeManagement();
				boolean ok = emp.updateEmployeeField(id, selected, newVal);
				if (ok) {
					JOptionPane.showMessageDialog(frame, "Employee updated successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
					// Refresh currentRow to reflect the new value
					Employee refreshed = new EmployeeManagement().getEmployeeByIdObject(id);
					if (refreshed != null) {
						currentRow = refreshed;
						String sel = ((String) fieldCombo.getSelectedItem()).toLowerCase();
						switch (sel) {
						case "name": newValueField.setText(currentRow.getName()); break;
						case "email": newValueField.setText(currentRow.getEmail()); break;
						case "phone": newValueField.setText(currentRow.getPhone()); break;
						}
					}
				} else {
					JOptionPane.showMessageDialog(frame, "Failed to update employee. Check ID or value.", "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		btnUpdate.setBounds(140, 150, 90, 25);
		btnUpdate.setEnabled(false);
		frame.getContentPane().add(btnUpdate);

		JButton btnBack = new JButton("Back");
		btnBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frame.dispose();
				Object parent = frame.getRootPane().getClientProperty("parentFrame");
				if (parent instanceof JFrame) {
					((JFrame) parent).setVisible(true);
				}
			}
		});
		btnBack.setBounds(250, 150, 90, 25);
		frame.getContentPane().add(btnBack);

		// When Check is clicked: verify existence and enable update controls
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
					fieldCombo.setEnabled(false);
					newValueField.setEnabled(false);
					btnUpdate.setEnabled(false);
					JOptionPane.showMessageDialog(frame, "No employee found with ID " + id, "Not found", JOptionPane.INFORMATION_MESSAGE);
					return;
				}
				// record found
				currentRow = found;
				fieldCombo.setEnabled(true);
				newValueField.setEnabled(true);
				btnUpdate.setEnabled(true);
				// autofill current value for the selected field
				String sel = ((String) fieldCombo.getSelectedItem()).toLowerCase();
				switch (sel) {
				case "name": newValueField.setText(currentRow.getName()); break;
				case "email": newValueField.setText(currentRow.getEmail()); break;
				case "phone": newValueField.setText(currentRow.getPhone()); break;
				}
				// show a quick overview
				JOptionPane.showMessageDialog(frame, "Record found:\nID: " + currentRow.getId() + "\nName: " + currentRow.getName() + "\nEmail: " + currentRow.getEmail() + "\nPhone: " + currentRow.getPhone(), "Found", JOptionPane.INFORMATION_MESSAGE);
			}
		});

		// When the selected field changes, autofill the current value (if loaded)
		fieldCombo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (currentRow == null) return;
				String sel = ((String) fieldCombo.getSelectedItem()).toLowerCase();
				switch (sel) {
				case "name": newValueField.setText(currentRow.getName()); break;
				case "email": newValueField.setText(currentRow.getEmail()); break;
				case "phone": newValueField.setText(currentRow.getPhone()); break;
				}
			}
		});
	}

	public JFrame getFrame() {
		return frame;
	}

}