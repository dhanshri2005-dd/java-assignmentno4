package AssignmentNo4;
import javax.swing.*;
	import java.awt.*;
	import java.awt.event.*;

	public class Q7 extends JFrame implements ActionListener {

	    private JTextField nameField;
	    private JButton greetButton;
	    private JLabel resultLabel;

	    public Q7() {
	        setTitle("Sample GUI");
	        setSize(400, 200);
	        setDefaultCloseOperation(EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);
	        
	        // Layout manager
	        setLayout(new FlowLayout());

	        // Components
	        add(new JLabel("Enter your name:"));
	        nameField = new JTextField(20);
	        add(nameField);

	        greetButton = new JButton("Greet");
	        greetButton.addActionListener(this);
	        add(greetButton);

	        resultLabel = new JLabel(" ");
	        add(resultLabel);
	    }

	    @Override
	    public void actionPerformed(ActionEvent e) {
	        String name = nameField.getText().trim();
	        if (!name.isEmpty()) {
	            resultLabel.setText("Hello, " + name + "!");
	        } else {
	            resultLabel.setText("Please enter your name.");
	        }
	    }
	}

	



