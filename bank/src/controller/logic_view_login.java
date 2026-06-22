package controller;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import java.io.IOException;

import model.user;
import model.userDAO;
import view.view_banco;
import view.view_login;

public class logic_view_login implements ActionListener {
	private view_login vl;

	
	public logic_view_login(view_login vl) {
		// TODO Auto-generated constructor stub
		super();
		this.vl = vl;
		this.vl.btn_ok.addActionListener(this);
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==vl.btn_ok) {
			validate(
					vl.text_user.getText(),getEchoPSW()
					);
		}
		
	}
	/**
	 * Metodo para validar las credenciales de usuario
	 * @param c
	 * @return
	 */
	private boolean validate(String...c) {
		try {
			user u=new userDAO().getDataUser();
			if(u.getUser().equals(c[0])) {
				if(u.getPws().equals(c[1])) {
					JOptionPane.showMessageDialog(vl,"Bienvenido!!!","LOGIN",JOptionPane.INFORMATION_MESSAGE);
					view_banco vista=new view_banco();
					
					new  logic_view_bank(vista);
					vista.setVisible(true);
					return true;
				}
			}
			JOptionPane.showMessageDialog(vl,"Credenciales Incorrectas","LOGIN",JOptionPane.WARNING_MESSAGE);
			
		}catch (IOException e) {
			// TODO: handle exception
		JOptionPane.showMessageDialog(vl,"Fuente desconocida","LOGIN", JOptionPane.ERROR_MESSAGE);
	}
	return false;
	}
	private String getEchoPSW() {
		String psw="";
		for(char c:vl.text_psw.getPassword()) {
			psw+=String.valueOf(c);
		}
		return psw;
		
	}
}

