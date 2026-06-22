package controller;

import java.io.IOException;
import java.util.Date;

import model.acount;
import model.acountDao;

public class mgAcount {
	private acountDao adao;
	private acount cuentaActual;
	public mgAcount() {
		this.cuentaActual= new acount(12345678, 200.0,0,0.0, new Date());
		
	}
	private int getRandom() {
		return (int)(Math.random()*10);
	}
	private double getMonto() {
		return Math.random()*100;
	}
	public synchronized void createAcount() {
		String numberAcount="12";
		for(int i=0;i<=7;i++) {
			numberAcount+=getRandom();
		}
		this.cuentaActual=new acount(Integer.parseInt(numberAcount), 200.0,0,0.0, new Date());
		adao= new acountDao( this.cuentaActual);
		try {
			adao.writerAcount();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public synchronized void deposito(double monto) {
		double nuevoSaldo = this.cuentaActual.getSaldo() + monto;
		this.cuentaActual.setSaldo(nuevoSaldo);
		this.cuentaActual.setMovimiento(1); 
		this.cuentaActual.setMonto(monto);
		this.cuentaActual.setFecha(new Date());
		adao = new acountDao(this.cuentaActual);
		try { 
			adao.writerAcount(); 
			} catch (IOException e) { 
				e.printStackTrace(); 
				}
	}
	
	public synchronized void retiro(double monto) {
		if(this.cuentaActual.getSaldo() >= monto) {
			double nuevoSaldo = this.cuentaActual.getSaldo() - monto;
			
			this.cuentaActual.setSaldo(nuevoSaldo);
			this.cuentaActual.setMovimiento(2);
			this.cuentaActual.setMonto(monto);
			this.cuentaActual.setFecha(new Date());
			
			adao = new acountDao(this.cuentaActual);
			try {
				adao.writerAcount(); 
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

	public synchronized acount consultarUltimoValor() {
		return this.cuentaActual;
	}

}
