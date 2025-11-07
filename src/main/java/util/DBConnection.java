package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	private static final String URL="jdbc:mysql://localhost:3306/participants_batch_db";
	private static final String USER="root";
	private static final String PASSWORD="Mysql@2025";
	
	public static Connection getConnection() {
		try {
			//Load this class (the driver) into memory and initialize it, so it can register itself with the JDBC system.
			Class.forName("com.mysql.cj.jdbc.Driver");//It loads the MySQL JDBC Driver class into memory at runtime.
			return DriverManager.getConnection(URL,USER,PASSWORD);
		} catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}

}
