package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controller.logic_view_login;

import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JPasswordField;

public class view_login extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public JButton btn_ok;
	public JTextField text_user;
	public JPasswordField text_psw;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					view_login frame = new view_login();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public view_login() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lbUusuario = new JLabel("USUARIO:");
		lbUusuario.setBounds(42, 11, 50, 14);
		contentPane.add(lbUusuario);
		
		JLabel lblClave = new JLabel("CLAVE:");
		lblClave.setBounds(42, 36, 50, 14);
		contentPane.add(lblClave);
		
		text_user = new JTextField();
		text_user.setBounds(121, 8, 94, 20);
		contentPane.add(text_user);
		text_user.setColumns(10);
		
		btn_ok = new JButton("Iniciar");
		btn_ok.setBounds(88, 105, 89, 23);
		contentPane.add(btn_ok);
		
		text_psw = new JPasswordField();
		text_psw.setBounds(121, 33, 94, 20);
		contentPane.add(text_psw);
		
		new logic_view_login(this); 

	}
}
