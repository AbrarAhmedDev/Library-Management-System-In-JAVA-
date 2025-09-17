package Model;

public class IssueBookModel {

	private int std_id;
	private int book_id;
	private String date;
	public IssueBookModel(int std_id, int book_id, String date) {
		super();
		this.std_id = std_id;
		this.book_id = book_id;
		this.date = date;
	}
	public int getStd_id() {
		return std_id;
	}
	public void setStd_id(int std_id) {
		this.std_id = std_id;
	}
	public int getBook_id() {
		return book_id;
	}
	public void setBook_id(int book_id) {
		this.book_id = book_id;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	
}
