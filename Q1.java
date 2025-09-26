package AssignmentNo4;
    import javax.swing.*;
	import java.awt.*;

	public class Q1 extends JFrame {
	    public Q1() {
	        setTitle("Vaccination Details");
	        setSize(400, 250);
	        setDefaultCloseOperation(EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);

	        JLabel nameLabel = new JLabel("Name:");
	        JTextField nameField = new JTextField(20);

	        JLabel doseLabel = new JLabel("Dose");
	        JCheckBox firstDose = new JCheckBox("1st Dose");
	        JCheckBox secondDose = new JCheckBox("2nd Dose");

	        JLabel vaccineLabel = new JLabel("Vaccine:");
	        JRadioButton covishield = new JRadioButton("Covishield");
	        JRadioButton covaxin = new JRadioButton("Covaxin");
	        JRadioButton sputnik = new JRadioButton("Sputnik V");

	        ButtonGroup vaccineGroup = new ButtonGroup();
	        vaccineGroup.add(covishield);
	        vaccineGroup.add(covaxin);
	        vaccineGroup.add(sputnik);

	        setLayout(new GridBagLayout());
	        GridBagConstraints gbc = new GridBagConstraints();

	        gbc.insets = new Insets(5,5,5,5);
	        gbc.anchor = GridBagConstraints.WEST;

	        gbc.gridx = 0; gbc.gridy = 0;
	        add(nameLabel, gbc);
	        gbc.gridx = 1; gbc.gridy = 0;
	        add(nameField, gbc);

	        gbc.gridx = 0; gbc.gridy = 1;
	        add(doseLabel, gbc);
	        gbc.gridx = 1; gbc.gridy = 1;
	        JPanel dosePanel = new JPanel();
	        dosePanel.add(firstDose);
	        dosePanel.add(secondDose);
	        add(dosePanel, gbc);

	        gbc.gridx = 0; gbc.gridy = 2;
	        add(vaccineLabel, gbc);
	        gbc.gridx = 1; gbc.gridy = 2;
	        JPanel vacPanel = new JPanel();
	        vacPanel.add(covishield);
	        vacPanel.add(covaxin);
	        vacPanel.add(sputnik);
	        add(vacPanel, gbc);
	    }

	    public static void main(String[] args) {
	        SwingUtilities.invokeLater(() -> new Q1().setVisible(true));
	    }
	}


