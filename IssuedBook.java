package Model;

import java.sql.Timestamp;
import java.util.Date;

/**
 * Model class for an issued book.
 * This class represents a row in the 'issued_books' table.
 */
public class IssuedBook {

    private int issueId;
    private int studentId;
    private int bookId;
    private Timestamp issueDate;
    private Timestamp dueDate;

    /**
     * Default constructor.
     */
    public IssuedBook() {
    }

    /**
     * Parameterized constructor to initialize an IssuedBook object.
     * @param issueId The ID of the issue record.
     * @param studentId The ID of the student who borrowed the book.
     * @param bookId The ID of the book that was issued.
     * @param issueDate The date and time when the book was issued.
     * @param dueDate The date and time when the book is due to be returned.
     */
    public IssuedBook(int issueId, int studentId, int bookId, Timestamp issueDate, Timestamp dueDate) {
        this.issueId = issueId;
        this.studentId = studentId;
        this.bookId = bookId;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
    }

    // Getters and Setters

    public int getIssueId() {
        return issueId;
    }

    public void setIssueId(int issueId) {
        this.issueId = issueId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public Timestamp getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(Timestamp issueDate) {
        this.issueDate = issueDate;
    }

    public Timestamp getDueDate() {
        return dueDate;
    }

    public void setDueDate(Timestamp dueDate) {
        this.dueDate = dueDate;
    }

    /**
     * Returns a string representation of the IssuedBook object.
     * @return A string containing the details of the issued book.
     */
    @Override
    public String toString() {
        return "IssuedBook{" +
                "issueId=" + issueId +
                ", studentId=" + studentId +
                ", bookId=" + bookId +
                ", issueDate=" + (issueDate != null ? new Date(issueDate.getTime()) : null) +
                ", dueDate=" + (dueDate != null ? new Date(dueDate.getTime()) : null) +
                '}';
    }
}