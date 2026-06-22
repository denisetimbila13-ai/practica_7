package controller;

import javax.swing.table.DefaultTableModel;

import model.acount;
import view.view_banco;

public class subprocessAcounts extends Thread{
	
	private mgAcount mga;
	private view_banco vista;
	
	public subprocessAcounts(mgAcount mga, view_banco vista) {
		super();
		this.mga= mga;
		this.vista =vista;
	}
	@Override
	public void run() {
		while(true){ 
		try {
			acount ultimaCopia =mga.consultarUltimoValor();
			DefaultTableModel modelo=(DefaultTableModel)vista.tabla.getModel();
			modelo.setRowCount(0);
			
			double deposito=0.0;
			double retiro= 0.0;
			
			if(ultimaCopia.getMovimiento()==1) {
				deposito =ultimaCopia.getMonto();
			}else if(ultimaCopia.getMovimiento() == 2) {
				retiro = ultimaCopia.getMonto();
			}
			modelo.addRow(new Object[] {
					ultimaCopia.getNumeroCuenta(),
					deposito,
					retiro,
					ultimaCopia.getSaldo()
				});
			
			Thread.sleep(3000);
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
	}
	}

