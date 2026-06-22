package model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class userDAO {
	private user u;
	public userDAO() {
		this.u=new user();
	}
	public userDAO(user u) {
		super();
		this.u= u;
	}	
	public user getDataUser()throws IOException {
		BufferedReader in=new BufferedReader(new FileReader("src/doc/user"));
		String texto="";//obtener datos del arcivo 
		String line;
		while ((line=in.readLine())!=null){
			if (!line.trim().isEmpty()) {
				texto += line.trim() + ".";
			}
		
		}
		in.close();//cerrar la conexion con el arcivo
		String[] partes = texto.split("\\.");
		u.setUser(texto.split("\\.")[0]);
		u.setPSW(texto.split("\\.")[1]);
		return u;
	}
}
