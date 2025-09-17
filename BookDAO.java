package DAO_Package;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import Database_Connection.DbConnection;
import Model.BookModel;

public class BookDAO {
	
	public boolean addbook(BookModel bookmodel) {
		String sql="Insert INTO books( title, author, isbn,genre,quantity )VALUES(?,?,?,?,?)";
		try(Connection conn=DbConnection.getConnection()){
			PreparedStatement statement=conn.prepareStatement(sql);
			statement.setString(1,bookmodel.getTitle());
			statement.setString(2,bookmodel.getAuthor());
			statement.setString(3,bookmodel.getIsbn());
			statement.setString(4,bookmodel.getGenre());
			statement.setString(5,bookmodel.getQuantity());
			return statement.executeUpdate()>0;
		}
		catch(SQLException e) {
			System.err.println("Error adding student : "+ e.getMessage());
			return false;
			
		}
	}

}
