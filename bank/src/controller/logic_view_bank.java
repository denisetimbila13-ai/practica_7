package controller;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

import view.view_banco;


public class logic_view_bank implements ActionListener {

    private view_banco vista;
    private mgAcount mga;
    private subprocessAcounts hilo1;
    private Random random;
    private AtomicInteger contador;

    public logic_view_bank(view_banco vista) {
        super();
        this.vista= vista;
        random = new Random();
        contador = new AtomicInteger(0);
        this.vista.btnCuentas.addActionListener(this);
        this.vista.btnDepositos.addActionListener(this);
        this.vista.btnPagos.addActionListener(this);
        this.mga= new mgAcount();
        this.hilo1 = new subprocessAcounts(mga, vista);
        this.hilo1.start();
    }
    
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()==vista.btnCuentas) {
			mga.createAcount();
			System.out.println("cuentas");
		}else if(e.getSource()==vista.btnDepositos) {
			mga.deposito(50.0);
			System.out.println("depositos");
		}else if(e.getSource()==vista.btnPagos) {
			mga.retiro(20.0);
			System.out.println("pagos");
			
		}
		
		}
	

    }