package Model;

public class ReturnBookModel {
    private int studentId;
    private int bookId;

    public ReturnBookModel(int studentId, int bookId) {
        this.studentId = studentId;
        this.bookId = bookId;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getBookId() {
        return bookId;
    }
}
