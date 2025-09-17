package Model;



import java.sql.Timestamp;

public class ReturnedBook {
    private int returnId;
    private int issueId;
    private String studentName;
    private String bookTitle;
    private Timestamp returnDate;
    private double fineAmount;

    public ReturnedBook(int returnId, int issueId, String studentName, String bookTitle, Timestamp returnDate, double fineAmount) {
        this.returnId = returnId;
        this.issueId = issueId;
        this.studentName = studentName;
        this.bookTitle = bookTitle;
        this.returnDate = returnDate;
        this.fineAmount = fineAmount;
    }

    public int getReturnId() { return returnId; }
    public int getIssueId() { return issueId; }
    public String getStudentName() { return studentName; }
    public String getBookTitle() { return bookTitle; }
    public Timestamp getReturnDate() { return returnDate; }
    public double getFineAmount() { return fineAmount; }
}
