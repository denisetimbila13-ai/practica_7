package view;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class view_banco extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public JButton btnCuentas;
	public JButton btnDepositos;
	public JButton btnPagos;

	public JTable tabla;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					view_banco frame = new view_banco();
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
	public view_banco() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		JPanel panelBotones = new JPanel();
		panelBotones.setLayout(new GridLayout(3, 1, 10, 10));

		btnCuentas = new JButton("Cuentas");
		btnDepositos = new JButton("Depositos");
		btnPagos = new JButton("Pagos");

		panelBotones.add(btnCuentas);
		panelBotones.add(btnDepositos);
		panelBotones.add(btnPagos);

		contentPane.add(panelBotones, BorderLayout.WEST);

		JPanel panelTabla = new JPanel();
	
		contentPane.add(panelTabla, BorderLayout.CENTER);
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(100, 20, 450, 350);
		contentPane.add(scrollPane);

		tabla = new JTable();
		tabla.setModel(new DefaultTableModel(
		    new Object[][] {},
		    new String[] {"Cuenta", "Deposito", "Retiro", "Saldo"}
		));

		scrollPane.setViewportView(tabla);
	}
}