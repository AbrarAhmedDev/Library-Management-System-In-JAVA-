package DAO_Package;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import Database_Connection.DbConnection;
import Model.DeleteStudentModel;

public class DeleteStudentDAO {

    public boolean deleteStudent(DeleteStudentModel student) {
        String sql = "DELETE FROM students WHERE student_id = ?";
        
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             
            stmt.setInt(1, student.getStudentId());
            int rowsDeleted = stmt.executeUpdate();
            
            
            return rowsDeleted > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting student: " + e.getMessage());
            return false;
        }
    }
}
