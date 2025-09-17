package DAO_Package;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import Database_Connection.DbConnection;
import Model.ReturnedBook;

public class ReturnedBookDAO {

    public List<ReturnedBook> getAllReturnedBooks() {
        List<ReturnedBook> list = new ArrayList<>();

        String sql = """
            SELECT rb.return_id, rb.issue_id, rb.return_date, rb.fine_amount,
                   s.name AS student_name, b.title AS book_title
            FROM returned_books rb
            JOIN issued_books ib ON rb.issue_id = ib.issue_id
            JOIN students s ON ib.student_id = s.student_id
            JOIN books b ON ib.book_id = b.book_id
        """;

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ReturnedBook rb = new ReturnedBook(
                    rs.getInt("return_id"),
                    rs.getInt("issue_id"),
                    rs.getString("student_name"),
                    rs.getString("book_title"),
                    rs.getTimestamp("return_date"),
                    rs.getDouble("fine_amount")
                );
                list.add(rb);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
