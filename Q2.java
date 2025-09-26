package AssignmentNo4;


	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.KeyAdapter;
	import java.awt.event.KeyEvent;

	public class Q2 extends JFrame {
	    private JTextArea textArea;
	    private JLabel charLabel, wordLabel;

	    public Q2() {
	        setTitle("Text Area with Word and Character Count");
	        setSize(500, 400);
	        setDefaultCloseOperation(EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);

	        textArea = new JTextArea(10, 40);
	        JScrollPane scrollPane = new JScrollPane(textArea);

	        charLabel = new JLabel("Characters: 0");
	        wordLabel = new JLabel("Words: 0");

	        textArea.addKeyListener(new KeyAdapter() {
	            public void keyReleased(KeyEvent e) {
	                String text = textArea.getText();
	                charLabel.setText("Characters: " + text.length());

	                String[] words = text.trim().split("\\s+");
	                if (text.trim().isEmpty()) {
	                    wordLabel.setText("Words: 0");
	                } else {
	                    wordLabel.setText("Words: " + words.length);
	                }
	            }
	        });

	        setLayout(new BorderLayout());
	        add(scrollPane, BorderLayout.CENTER);

	        JPanel bottomPanel = new JPanel();
	        bottomPanel.add(charLabel);
	        bottomPanel.add(wordLabel);
	        add(bottomPanel, BorderLayout.SOUTH);
	    }

	    public static void main(String[] args) {
	        SwingUtilities.invokeLater(() -> new Q2().setVisible(true));
	    }
	

}
