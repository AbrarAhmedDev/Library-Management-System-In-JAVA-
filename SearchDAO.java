package DAO_Package;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import Database_Connection.DbConnection;
import Model.SearchModel;

public class SearchDAO {

    public SearchModel searchStudentById(int studentId) {
        String sql = "SELECT * FROM students WHERE student_id = ?";
        
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql)) {
            
            statement.setInt(1, studentId);
            ResultSet rs = statement.executeQuery();
            
            if (rs.next()) {
                SearchModel student = new SearchModel();
                student.setId(rs.getInt("student_id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setPhone(rs.getString("phone"));
                student.setRegisteredAt(rs.getTimestamp("registered_at"));
                return student;
            }
            
        } catch (SQLException e) {
            System.err.println("Error searching student: " + e.getMessage());
        }
        return null; // No student found
    }
}
