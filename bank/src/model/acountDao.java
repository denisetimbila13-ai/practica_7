package model;

import java.io.FileWriter;
import java.io.IOException;

public class acountDao {

	private acount acount;
	private final String path = "src/resources/";

	public acountDao() {
		super();
		this.acount = new acount();
	}

	public acountDao(model.acount acount) {
		super();
		this.acount = acount;
	}

	public boolean writerAcount() throws IOException {

		FileWriter out = new FileWriter(
				path + acount.getNumeroCuenta() + ".txt",
				true);

		out.write(acount.toString());
		out.close();

		return true;
	}
}