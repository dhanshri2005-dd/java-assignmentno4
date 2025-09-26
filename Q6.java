package AssignmentNo4;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Q6 extends JFrame implements ActionListener {

    private JTextField nameField, ageField;
    private JComboBox<String> genderCombo;
    private JButton submitBtn;
    private JTextArea displayArea;

    public Q6() {
        setTitle("User Details Form");
        setSize(400, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Components
        JLabel nameLabel = new JLabel("Name:");
        nameField = new JTextField(20);

        JLabel ageLabel = new JLabel("Age:");
        ageField = new JTextField(5);

        JLabel genderLabel = new JLabel("Gender:");
        String[] genders = {"Male", "Female", "Other"};
        genderCombo = new JComboBox<>(genders);

        submitBtn = new JButton("Submit");
        submitBtn.addActionListener(this);

        displayArea = new JTextArea(8, 30);
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);

        // Layout - using GridBagLayout for flexibility
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        add(nameLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        add(ageLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        add(ageField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        add(genderLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        add(genderCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        add(submitBtn, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        add(scrollPane, gbc);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String name = nameField.getText().trim();
        String age = ageField.getText().trim();
        String gender = (String) genderCombo.getSelectedItem();

        if(name.isEmpty() || age.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter all details", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int ageInt = Integer.parseInt(age);
            displayArea.append("Name: " + name + "\n");
            displayArea.append("Age: " + ageInt + "\n");
            displayArea.append("Gender: " + gender + "\n");
            displayArea.append("------------------------\n");

            // Clear input fields
            nameField.setText("");
            ageField.setText("");
            genderCombo.setSelectedIndex(0);

        } catch(NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric age", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Q6().setVisible(true);
        });
    }
}

	
