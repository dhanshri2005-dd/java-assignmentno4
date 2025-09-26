package AssignmentNo4;
	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.*;

	public class Q8 extends JFrame implements ActionListener {

	    private JTextField nameField, emailField;
	    private JComboBox<String> genderCombo;
	    private JButton submitButton;
	    private JTextArea outputArea;

	    public Q8() {
	        setTitle("User Registration Form");
	        setSize(450, 350);
	        setDefaultCloseOperation(EXIT_ON_CLOSE);
	        setLocationRelativeTo(null); // center the window
	        setLayout(new BorderLayout());

	        // Panel for input fields
	        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
	        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

	        // Name
	        inputPanel.add(new JLabel("Name:"));
	        nameField = new JTextField();
	        inputPanel.add(nameField);

	        // Email
	        inputPanel.add(new JLabel("Email:"));
	        emailField = new JTextField();
	        inputPanel.add(emailField);

	        // Gender
	        inputPanel.add(new JLabel("Gender:"));
	        String[] genders = { "Male", "Female", "Other" };
	        genderCombo = new JComboBox<>(genders);
	        inputPanel.add(genderCombo);

	        // Submit Button
	        inputPanel.add(new JLabel()); // empty cell
	        submitButton = new JButton("Submit");
	        submitButton.addActionListener(this);
	        inputPanel.add(submitButton);

	        // Output area
	        outputArea = new JTextArea(6, 30);
	        outputArea.setEditable(false);
	        JScrollPane scrollPane = new JScrollPane(outputArea);

	        // Add components to frame
	        add(inputPanel, BorderLayout.NORTH);
	        add(scrollPane, BorderLayout.CENTER);
	    }

	    @Override
	    public void actionPerformed(ActionEvent e) {
	        String name = nameField.getText().trim();
	        String email = emailField.getText().trim();
	        String gender = (String) genderCombo.getSelectedItem();

	        if (name.isEmpty() || email.isEmpty()) {
	            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
	        } else {
	            outputArea.append("Name: " + name + "\n");
	            outputArea.append("Email: " + email + "\n");

}
	    }
	}
