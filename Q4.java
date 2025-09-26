package AssignmentNo4;
import javax.swing.*;
	import java.awt.*;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;

	public class Q4 extends JFrame implements ActionListener {
	    private JTextField userField;
	    private JPasswordField passField;
	    private JButton loginBtn, resetBtn;
	    private int attempts = 0;

	    public Q4() {
	        setTitle("Login Verification");
	        setSize(350, 200);
	        setDefaultCloseOperation(EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);

	        JLabel userLabel = new JLabel("Username:");
	        JLabel passLabel = new JLabel("Password:");

	        userField = new JTextField(15);
	        passField = new JPasswordField(15);

	        loginBtn = new JButton("Login");
	        resetBtn = new JButton("Reset");

	        loginBtn.addActionListener(this);
	        resetBtn.addActionListener(this);

	        setLayout(new GridBagLayout());
	        GridBagConstraints gbc = new GridBagConstraints();

	        gbc.insets = new Insets(5,5,5,5);
	        gbc.anchor = GridBagConstraints.WEST;

	        gbc.gridx = 0; gbc.gridy = 0;
	        add(userLabel, gbc);
	        gbc.gridx = 1; gbc.gridy = 0;
	        add(userField, gbc);

	        gbc.gridx = 0; gbc.gridy = 1;
	        add(passLabel, gbc);
	        gbc.gridx = 1; gbc.gridy = 1;
	        add(passField, gbc);

	        gbc.gridx = 0; gbc.gridy = 2;
	        add(loginBtn, gbc);
	        gbc.gridx = 1; gbc.gridy = 2;
	        add(resetBtn, gbc);
	    }

	    public void actionPerformed(ActionEvent e) {
	        if (e.getSource() == loginBtn) {
	            String user = userField.getText();
	            String pass = new String(passField.getPassword());

	            if (user.equals("admin") && pass.equals("password")) {
	                JOptionPane.showMessageDialog(this, "Login successful");
	                attempts = 0;
	            } else {
	                attempts++;
	                if (attempts >= 3) {
	                    JOptionPane.showMessageDialog(this, "Login Failed");
	                    loginBtn.setEnabled(false);
	                } else {
	                    JOptionPane.showMessageDialog(this, "Username or Password is incorrect");
	                }
	            }
	        } else if (e.getSource() == resetBtn) {
	            userField.setText("");
	            passField.setText("");
	            attempts = 0;
	            loginBtn.setEnabled(true);
	        }
	    }

	    public static void main(String[] args) {
	        SwingUtilities.invokeLater(() -> new Q4().setVisible(true));
	   
	}

}
