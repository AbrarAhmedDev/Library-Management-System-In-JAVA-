package DAO_Package;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import Database_Connection.DbConnection;
import Model.IssueBookModel;

public class IssueBookDAO {
	
		
		public boolean issueBook(IssueBookModel issuebook) {
			
			String sql="Insert INTO issued_books( student_id , book_id ,due_date) VALUES (?,?,?)";
			try(Connection conn=DbConnection.getConnection();
					PreparedStatement statement=conn.prepareStatement(sql)){
				statement.setInt(1,issuebook.getStd_id());
				statement.setInt(2,issuebook.getBook_id());
				statement.setString(3, issuebook.getDate());
				
				return statement.executeUpdate()>0;
				} catch(SQLException e) {
					System.err.println("Error adding student : "+ e.getMessage());
					return false;
				}
					
					}


		
		
		

	}


