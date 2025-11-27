package bookMain;

public class Book {

	private static int counter=1;
	private int bookID;
	private String bookTitle;
	private String bookAuthor;
	private int noOfPages;
	private static int quantity;
	private double bookPrice;
	
	
	public Book(String bookTitle, String bookAuthor,int noOfPages, double bookPrice,int qty) {
		
		this.bookID = ++counter;
		this.bookTitle = bookTitle;
		this.bookAuthor = bookAuthor;
		this.noOfPages = noOfPages;
		this.bookPrice = bookPrice;
		this.quantity = 1;
	}

	public int getBookID() {
		return bookID;
	}

	public void setBookID(int bookID) {
		this.bookID = bookID;
	}

	public String getBookTitle() {
		return bookTitle;
	}

	public void setBookTitle(String bookTitle) {
		this.bookTitle = bookTitle;
	}

	public String getBookAuthor() {
		return bookAuthor;
	}

	public void setBookAuthor(String bookAuthor) {
		this.bookAuthor = bookAuthor;
	}

	public double getBookPrice() {
		return bookPrice;
	}

	public void setBookPrice(double bookPrice) {
		this.bookPrice = bookPrice;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public int getNoOfPages() {
		return noOfPages;
	}

	public void setNoOfPages(int noOfPages) {
		this.noOfPages = noOfPages;
	}

	
	
	@Override
	public String toString() {
		return "Book [bookTitle=" + bookTitle + ", bookAuthor=" + bookAuthor + ", quantity=" + quantity + ", bookPrice="
				+ bookPrice + "]";
	}

}
