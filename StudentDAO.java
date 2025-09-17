package DAO_Package;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import Database_Connection.DbConnection;
import Model.SearchModel;
import Model.StudentModel;

public class StudentDAO {
	
	public boolean addstudent(StudentModel student) {
		
		String sql="Insert INTO students(name, email ,phone ) VALUES (?,?,?)";
		try(Connection conn=DbConnection.getConnection();
				PreparedStatement statement=conn.prepareStatement(sql)){
			statement.setString(1,student.getName());
			statement.setString(2, student.getEmail());
			statement.setString(3, student.getPhone());
			
			return statement.executeUpdate()>0;
			} catch(SQLException e) {
				System.err.println("Error adding student : "+ e.getMessage());
				return false;
			}
				
				}


	
	
	

}
