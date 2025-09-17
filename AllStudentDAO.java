package DAO_Package;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import Database_Connection.DbConnection;
import Model.showAllModel;

import java.time.LocalDateTime;

public class AllStudentDAO {

    public List<showAllModel> getAllStudents() {
        List<showAllModel> studentList = new ArrayList<>();

        String query = "SELECT * FROM students";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
            	showAllModel student = new showAllModel();
                student.setStudentId(rs.getInt("student_id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setPhone(rs.getString("phone"));
                Timestamp timestamp = rs.getTimestamp("registered_at");
                if (timestamp != null) {
                    student.setRegisteredAt(timestamp.toLocalDateTime());
                }

                studentList.add(student);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return studentList;
    }
}
