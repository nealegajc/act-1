import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class DiagnosticDashboard extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DiagnosticDashboard frame = new DiagnosticDashboard();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}


	public DiagnosticDashboard() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		JButton btnNewButton = new JButton("Run Diagnostic");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String javaVer = System.getProperty("java.version");
				String osName = System.getProperty("os.name");
				String userDir = System.getProperty("user.dir");

				textArea.setText("--- PRODUCTION ENVIRONMENT REPORT ---\n");
				textArea.append("Java Version: " + javaVer + "\n");
				textArea.append("Operating System: " + osName + "\n");
				textArea.append("Project Path: " + userDir + "\n");
				textArea.append("Status: READY FOR ADVANCED ARCHITECTURE");
				
			}
		});
		contentPane.add(btnNewButton);
		
		JLabel lblNewLabel = new JLabel("System Integration Diagnostic");
		contentPane.add(lblNewLabel);
		
		textArea = new JTextArea();
		contentPane.add(textArea);
	}

}
