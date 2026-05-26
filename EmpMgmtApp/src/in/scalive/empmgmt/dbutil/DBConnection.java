package in.scalive.empmgmt.dbutil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	  private static Connection conn;
	  static {
		  try {
			  conn=DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/xe","javabked","javastudent");
			  System.out.println("Connected successfully to the database");
		  }catch(SQLException ex) {
			  System.out.println("Error in opening the conn:"+ex.getMessage());
			  System.exit(1);
		  }
	  }
	  public static Connection getConnection() {
		  return conn;
	  }
	  public static void closeConnection() {
		  try {
			  conn.close();
			  System.out.println("Disconnected successfully from the DB");
		  }catch(SQLException ex) {
			  System.out.println("Error in closing the conn:"+ex.getMessage());
			  
		  }
	  }
	  
}
