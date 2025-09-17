package Database_Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
	private static Connection connection;
	public static Connection getConnection() throws SQLException {
		if(connection==null|| connection.isClosed()) {
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				connection=DriverManager.getConnection(DbConfig.URL,DbConfig.USERNAME,DbConfig.PASSWORD);
			}catch(ClassNotFoundException e) {
				 e.printStackTrace();
				
			}
			catch (SQLException e) {
                System.err.println("Failed to connect to the database.");
                throw e; 
            }
			
		}
		
		return connection;
		
	}
	
	public static void CloseConnection() {
		try {
			if(connection!=null || !connection.isClosed()) {
				connection.isClosed();
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
	}

}
