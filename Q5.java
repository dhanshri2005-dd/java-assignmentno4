package AssignmentNo4;
	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;

	public class Q5 extends JFrame implements ActionListener {
	    private JTextField nameField;
	    private JCheckBox dose1;
	    private JCheckBox dose2;
	    private JComboBox<String> vaccineCombo;
	    private JButton showBtn;
	    private JLabel displayLabel;

	    public Q5() {
	        setTitle("Vaccination Details");
	        setSize(400, 250);
	        setDefaultCloseOperation(EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);

	        JLabel nameLabel = new JLabel("Name:");
	        nameField = new JTextField(15);

	        JLabel vaccineLabel = new JLabel("Vaccine:");
	        String[] vaccines = {"Covishield", "Covaxin", "Sputnik V"};
	        vaccineCombo = new JComboBox<>(vaccines);

	        dose1 = new JCheckBox("1st Dose Taken");
	        dose2 = new JCheckBox("2nd Dose Taken");

	        showBtn = new JButton("Show");
	        displayLabel = new JLabel();

	        showBtn.addActionListener(this);

	        setLayout(new GridBagLayout());
	        GridBagConstraints gbc = new GridBagConstraints();

	        gbc.insets = new Insets(5,5,5,5);
	        gbc.anchor = GridBagConstraints.WEST;

	        gbc.gridx = 0; gbc.gridy = 0;
	        add(nameLabel, gbc);
	        gbc.gridx = 1; gbc.gridy = 0;
	        add(nameField, gbc);

	        gbc.gridx = 0; gbc.gridy = 1;
	        add(vaccineLabel, gbc);
	        gbc.gridx = 1; gbc.gridy = 1;
	        add(vaccineCombo, gbc);

	        gbc.gridx = 0; gbc.gridy = 2;
	        add(dose1, gbc);
	        gbc.gridx = 1; gbc.gridy = 2;
	        add(dose2, gbc);

	        gbc.gridx = 0; gbc.gridy = 3;
	        add(showBtn, gbc);
	        gbc.gridx = 1; gbc.gridy = 3;
	        add(displayLabel, gbc);
	    }

	    public void actionPerformed(ActionEvent e) {
	        String name = nameField.getText();
	        String vaccine = (String) vaccineCombo.getSelectedItem();
	        String firstDoseStatus = dose1.isSelected() ? "Yes" : "No";

	        displayLabel.setText("Name: " + name + ", Vaccine: " + vaccine + ", 1st Dose Taken: " + firstDoseStatus);
	    }

	    public static void main(String[] args) {
	        SwingUtilities.invokeLater(() -> new Q5().setVisible(true));
	    }
	}


