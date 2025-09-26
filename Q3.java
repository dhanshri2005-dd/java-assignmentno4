package AssignmentNo4;
import javax.swing.*;
	import java.awt.*;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;

	public class Q3 extends JFrame implements ActionListener {
	    private JComboBox<String> langCombo;
	    private JLabel displayLabel;
	    private JButton showBtn;

	    public Q3() {
	        setTitle("Language Selector");
	        setSize(400, 150);
	        setDefaultCloseOperation(EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);

	        String[] languages = {"Java", "Python", "C++", "JavaScript", "Ruby"};

	        langCombo = new JComboBox<>(languages);
	        showBtn = new JButton("Show");
	        displayLabel = new JLabel("Selected Language: ");

	        showBtn.addActionListener(this);

	        setLayout(new FlowLayout());
	        add(langCombo);
	        add(showBtn);
	        add(displayLabel);
	    }

	    public void actionPerformed(ActionEvent e) {
	        String selected = (String) langCombo.getSelectedItem();
	        displayLabel.setText("Selected Language: " + selected);
	    }

	    public static void main(String[] args) {
	        SwingUtilities.invokeLater(() -> new Q3().setVisible(true));
	    }


}
