package DAO_Package;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import Database_Connection.DbConnection;

public class ReturnBookDAO {

    public boolean returnBook(int studentId, int bookId) {
        String findIssueSql = "SELECT issue_id FROM issued_books WHERE student_id = ? AND book_id = ? ORDER BY issue_date DESC LIMIT 1";
        String insertReturnSql = "INSERT INTO returned_books (issue_id, return_date) VALUES (?, NOW())";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement findStmt = conn.prepareStatement(findIssueSql)) {

            findStmt.setInt(1, studentId);
            findStmt.setInt(2, bookId);
            ResultSet rs = findStmt.executeQuery();

            if (rs.next()) {
                int issueId = rs.getInt("issue_id");

                try (PreparedStatement insertStmt = conn.prepareStatement(insertReturnSql)) {
                    insertStmt.setInt(1, issueId);
                    return insertStmt.executeUpdate() > 0;
                }

            } else {
                System.err.println("No issued book found for studentId: " + studentId + ", bookId: " + bookId);
                return false;
            }

        } catch (SQLException e) {
            System.err.println("Error returning book: " + e.getMessage());
            return false;
        }
    }
}
