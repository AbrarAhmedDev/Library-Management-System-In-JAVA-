package DAO_Package;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import Database_Connection.DbConnection;
import Model.IssuedBook;

// Assuming you have a DAOConnection class in a package, e.g., com.example.db
// import com.example.db.DAOConnection; // Adjust package as per your project structure

/**
 * Data Access Object (DAO) for handling 'issued_books' table operations.
 */
public class IssuedBookDAO {

    // If your DAOConnection class is not in the default package,
    // you'll need to import it or ensure it's accessible.
    // For this example, I'm assuming DAOConnection.getConnection() is a static method.

    /**
     * Retrieves all issued books from the database.
     *
     * @return A list of IssuedBook objects, or an empty list if no books are found or an error occurs.
     */
    public List<IssuedBook> getAllIssuedBooks() {
        List<IssuedBook> issuedBooksList = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // The SQL query to select all records from the issued_books table.
        // It's good practice to select specific columns rather than using '*'.
        String sql = "SELECT issue_id, student_id, book_id, issue_date, due_date FROM issued_books";

        try {
            // Obtain database connection from your DAOConnection class
            // This is an assumed static method. Replace with your actual connection mechanism.
            conn = DbConnection.getConnection(); // Make sure DAOConnection is accessible

            if (conn == null) {
                System.err.println("Failed to establish database connection.");
                return issuedBooksList; // Return empty list if connection fails
            }

            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            // Iterate through the result set and create IssuedBook objects
            while (rs.next()) {
                int issueId = rs.getInt("issue_id");
                int studentId = rs.getInt("student_id");
                int bookId = rs.getInt("book_id");
                Timestamp issueDate = rs.getTimestamp("issue_date");
                Timestamp dueDate = rs.getTimestamp("due_date");

                IssuedBook issuedBook = new IssuedBook(issueId, studentId, bookId, issueDate, dueDate);
                issuedBooksList.add(issuedBook);
            }

        } catch (SQLException e) {
            System.err.println("SQL Error fetching issued books: " + e.getMessage());
            // Optionally, log the exception or handle it more gracefully
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Error fetching issued books: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close resources in the finally block to ensure they are always closed
            try {
                if (rs != null) {
                    rs.close();
                }
                if (pstmt != null) {
                    pstmt.close();
                }
                if (conn != null) {
                    // If your DAOConnection manages connection pooling,
                    // you might release the connection instead of closing it.
                    // For simplicity, this example closes it.
                    conn.close();
                }
            } catch (SQLException e) {
                System.err.println("Error closing database resources: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return issuedBooksList;
    }

    // You can add other CRUD (Create, Read, Update, Delete) methods here as needed.
    // For example:
    // public boolean addIssuedBook(IssuedBook book) { ... }
    // public boolean updateDueDate(int issueId, Timestamp newDueDate) { ... }
    // public boolean deleteIssuedBook(int issueId) { ... }
    // public IssuedBook getIssuedBookById(int issueId) { ... }
}
