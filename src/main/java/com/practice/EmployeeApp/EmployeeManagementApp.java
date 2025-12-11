package com.practice.EmployeeApp;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.SwingConstants;
public class EmployeeManagementApp {

	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EmployeeManagementApp window = new EmployeeManagementApp();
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
	public EmployeeManagementApp() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame("Employee Management App");
		frame.getContentPane().setBackground(Color.DARK_GRAY);
		frame.setMinimumSize(new Dimension(520, 360));
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(new BorderLayout(10, 10));

		// Header label
		JLabel lblNewLabel = new JLabel("Employee Management App", SwingConstants.CENTER);
		lblNewLabel.setForeground(Color.WHITE);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
		frame.getContentPane().add(lblNewLabel, BorderLayout.NORTH);

		// Center panel with GridLayout for buttons (responsive)
		JPanel centerPanel = new JPanel(new GridLayout(3, 2, 20, 20));
		centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		centerPanel.setBackground(Color.DARK_GRAY);

		JButton displayEmp = new JButton("Employees detail");
		displayEmp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Open the GetEmployeeDetails window and hide main
				GetEmployeeDetails window = new GetEmployeeDetails(frame);
				window.getFrame().setVisible(true);
				frame.setVisible(false);
			}
		});
		centerPanel.add(displayEmp);

		JButton displayEmpByID = new JButton("Employee detail by ID");
		displayEmpByID.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Open the GetEmployeeByID window and hide main
				GetEmployeeByID window = new GetEmployeeByID(frame);
				window.getFrame().setVisible(true);
				frame.setVisible(false);
			}
		});
		centerPanel.add(displayEmpByID);

		JButton AddEmployee = new JButton("Add Employee");
		AddEmployee.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Open the AddEmployee window and hide main
				AddEmployee window = new AddEmployee(frame);
				window.getFrame().setVisible(true);
				frame.setVisible(false);
			}
		});
		centerPanel.add(AddEmployee);

		JButton UpdateEmployee = new JButton("Update Employee");
		UpdateEmployee.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Open the UpdateEmployee window and hide main
				UpdateEmployee window = new UpdateEmployee(frame);
				window.getFrame().setVisible(true);
				frame.setVisible(false);
			}
		});
		centerPanel.add(UpdateEmployee);

		JButton DeleteEmployee = new JButton("Delete Employee");
		DeleteEmployee.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Open the DeleteEmployee window and hide main
				DeleteEmployee window = new DeleteEmployee(frame);
				window.getFrame().setVisible(true);
				frame.setVisible(false);
			}
		});
		centerPanel.add(DeleteEmployee);

		JButton Exit = new JButton("Exit");
		Exit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Exit the application
				System.exit(0);
			}
		});
		centerPanel.add(Exit);

		frame.getContentPane().add(centerPanel, BorderLayout.CENTER);

		// Make sure buttons resize nicely by packing and centering window
		frame.pack();
		frame.setLocationRelativeTo(null);
	}

	// Provide public accessor so other windows can show the main frame
	public JFrame getFrame() {
		return frame;
	}
}