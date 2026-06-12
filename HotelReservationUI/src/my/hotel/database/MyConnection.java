
package my.hotel.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MyConnection {
	
	public Connection getConnection() {
		
		String forName = "com.mysql.cj.jdbc.Driver";
		
		try {
			Class.forName(forName);
			System.out.println("\nDriver Loaded Successfully");

		} catch (ClassNotFoundException ex) {
			System.out.println("\nDriver Failed To Load Succesfully");
			System.out.println(ex.getMessage());

		}
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException ex) {

			System.out.println(ex.getMessage());

		}

		Connection con = null;

		try {
			con = DriverManager.getConnection("jdbc:mysql://localhost/hotel_managementsystem", "root", "");
		} catch (SQLException ex) {

			System.out.println(ex.getMessage());

		}
		return con;
	}

}