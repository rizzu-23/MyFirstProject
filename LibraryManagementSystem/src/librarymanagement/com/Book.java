package librarymanagement.com;

public class Book {

	private int bookId;
	private String bookName;
	private String authorName;
	private boolean available;

	public Book(int bookId, String bookName, String authorName) {
		this.bookId = bookId;
		this.bookName = bookName;
		this.authorName = authorName;
		this.available = true;
	}

	public int getBookId() {
		return bookId;
	}

	public String getBookName() {
		return bookName;
	}

	public String getAuthorName() {
		return authorName;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}
}