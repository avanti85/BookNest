package bookMain;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class BookService {

	private List<Book> bookList = new ArrayList<Book>();//main list
	private Scanner sc = new Scanner(System.in);

	private String query;
	private static Connection con;
	private  static PreparedStatement st,st2;
	private static Statement ct;
	private static ResultSet rs;

	public static void closeCon() throws SQLException {
		con.close();
//		st.close();
		//    	rs.close();
	}

	public BookService() {
		bookList = new ArrayList<Book>();//[]
	}

	public void increaseQuantity(String title) throws SQLException {

		query = "update books set quantity=quantity+1 where title =?";

		con = DBConnection.getConnection(); //
		st = con.prepareStatement(query);

		st.setString(1, title);
		int rows = st.executeUpdate();

		if (rows > 0) {
			System.out.println(" Quantity increased successfully for book: " + title);
		}

		closeCon();
        st.close();
	}

	public void decreaseQuantity(String title) throws SQLException, BooksOutOfStockException {

		String select = "SELECT quantity FROM books WHERE title = ?";
		String update = "UPDATE books SET quantity = quantity - 1 WHERE title = ?";

		 con = DBConnection.getConnection();
		 st = con.prepareStatement(select);

		st.setString(1, title);
		rs = st.executeQuery();

		if(rs.next()) {

			if(rs.getInt("quantity")<=0) {
				throw new BooksOutOfStockException("Error :- Book " +title + "out of stock!!");
			}

			st2 = con.prepareStatement(update);
			st2.setString(1, title);
			st2.executeUpdate();

			closeCon();
			st.close();
			//		 System.out.println("Decreased quanity successfully for book: " +title);
		}
	}

	//1.add book
	public void addBook(Book book) throws SQLException {

		String query = "Insert into books (title,author,no_of_pages,price,quantity) values (?,?,?,?,?)";
		
		try {
			con = DBConnection.getConnection();
			st = con.prepareStatement(query);

			st.setString(1,book.getBookTitle());
			st.setString(2, book.getBookAuthor());
			st.setInt(3, book.getNoOfPages());
			st.setDouble(4, book.getBookPrice());
			st.setInt(5, book.getQuantity());
			st.executeUpdate();

			System.out.println(book.getBookTitle()+" Book Added Successfully...");

		} catch (SQLException e) {

			e.printStackTrace();
		}
		closeCon();
		st.close();
	}

	//	public void addBook(Book book) {
	//		bookList.add(book);
	//		System.out.println(book.getBookTitle()+" Book Added Successfully...");
	//		}
	//	public void removeBook(Book book) {
	//		bookList.remove(book);
	//		System.out.println(book.getBookTitle()+" Book Added Successfully...");
	//	}
	//2.remove book
	public void removeBook(String title) throws SQLException{

		 query = "delete from books where title=?";
		
		try {
			con = DBConnection.getConnection();
			st = con.prepareStatement(query);

					st.setString(1, title);
					
			int rows = st.executeUpdate();

			if (rows > 0) {
				System.out.println(title + " removed successfully!");
			}

		} catch (SQLException e) {
			System.out.println("Something interrupt!!" +e.getMessage());
		}
		closeCon();
		st.close();

		//				bookList.remove(title);
		//				System.out.println(title.getBookTitle() + " Book Removed Successfully...");
	}

	//3.update book 
	public void updateBook(double price,String title) throws SQLException {

		query = "UPDATE books SET price = ? WHERE title = ?";

		try {
		con = DBConnection.getConnection();
	   st = con.prepareStatement(query);


			st.setDouble(1, price);  
			st.setString(2, title);   

			int rows = st.executeUpdate(); 

			if (rows > 0) {
				System.out.println(" Price updated successfully for book: " + title);
			}
		} catch (SQLException e) {
			System.out.println("Something interrupt!!" +e.getMessage());
		}
		closeCon();
		st.close();
		//				book.setBookPrice(price);
	}

	//4.display one book
	public void displayBook(String title) throws SQLException {

		//				System.out.println("\t-------------- " + book.getBookTitle()+ " Details -------------");
		//				System.out.println("\tBook Title : " +book.getBookTitle());
		//				System.out.println("\tBook Author Name : "+book.getBookAuthor());
		//				System.out.println("\tPrice : "+book.getBookPrice());
		//				System.out.println("\t-----------------------------------------------");

		query = "select * from books where title = ?";
		
       try {
		con = DBConnection.getConnection();
			st = con.prepareStatement(query);

			st.setString(1, title);

			rs = st.executeQuery();

			if(rs.next()) {
				System.out.println("\t-------------- Book Details ------------");
				System.out.println("\t\tBook ID : " +rs.getInt(1));
				System.out.println("\t\tBook Title : " +rs.getString(2));
				System.out.println("\t\tBook Author : "+rs.getString(3));
				System.out.println("\t\tNo Of Pages : "+rs.getInt(4));
				System.out.println("\t\tBook Price : " +rs.getDouble(5));
				System.out.println("\t------------------------------------------");
			}

		} catch (SQLException e) {
			System.out.println("Something interrupt!!" +e.getMessage());
		}
       
		closeCon();
		st.close();
		rs.close();
		}

	public void displayAllBooks() throws SQLException {

		//		System.out.println("----------------------------------------------------------------------------------------------------------------------");
		//		System.out.println("|\t Book ID \t|\t Book Title \t|\t Author Name \t|\t Price \t|\t Quantity \t|");
		//		System.out.println("----------------------------------------------------------------------------------------------------------------------");
		//		bookList.forEach(val->System.out.println("|\t "+val.getBookID() +" \t|\t "+val.getBookTitle() + " \t|\t " +val.getBookAuthor() +" \t|\t " + val.getBookPrice() +" \t|\t " +val.getQuantity() +" \t|"));
		//		System.out.println("----------------------------------------------------------------------------------------------------------------------");

		query = "select * from books";
		try {
		con = DBConnection.getConnection();
				 ct = con.createStatement();
				
			rs = ct.executeQuery(query);

			System.out.println("┌──────────┬──────────────────────────┬──────────────────────┬────────────┬───────────┬────────────┐");
			System.out.printf ("│ %-8s │ %-24s │ %-20s │ %-10s │ %-9s │ %-10s │%n",
					"BookID", "Book Title", "Author Name", "NoOfPages", "Price", "Quantity");
			System.out.println("├──────────┼──────────────────────────┼──────────────────────┼────────────┼───────────┼────────────┤");

			while (rs.next()) {
				System.out.printf("│ %-8d │ %-24s │ %-20s │ %-10d │ %-9.2f │ %-10d │%n",
						rs.getInt(1),   
						rs.getString(2),
						rs.getString(3),
						rs.getInt(4),   
						rs.getDouble(5),
						rs.getInt(6)); 
			}

			System.out.println("└──────────┴──────────────────────────┴──────────────────────┴────────────┴───────────┴────────────┘");

			//
			//			System.out.println("-------------------------------------------------------- All Books -------------------------------------------------------");
			//			System.out.println("|\tBookID\t|\tBook Title\t|\tAuthor Name\t|\tNoOfPages\t|\tPrice\t|\tQuantity\t|");
			//			System.out.println("---------------------------------------------------------------------------------------------------------------------------");
			//			while(rs.next()) { 
			//				System.out.println("|\t "+rs.getInt(1) +" \t|\t "+ rs.getString(2) + " \t|\t " + rs.getString(3) +" \t|\t\t " + rs.getInt(4) +"  \t\t|\t\t  " + rs.getDouble(5) +"  \t\t|\t\t  " +rs.getInt(6) +"  \t|");
			//			}
			//			System.out.println("----------------------------------------------------------------------------------------------------------------------------");
		} catch (SQLException e) {
			System.out.println("Something interrupt!!" +e.getMessage());
		}
		closeCon();
		ct.close();
		rs.close();
	}

	public  void filterByAuthor(String author) throws SQLException {

	    query = "SELECT * FROM books WHERE author = ?";

	    try {
	    con = DBConnection.getConnection();
	     st = con.prepareStatement(query);

			st.setString(1, author);
			rs = st.executeQuery();


			System.out.println("\nBooks Written By " +author);
			System.out.println("\n\t--------------------------------------------------------------------");
			System.out.printf("\t| %-10s | %-25s | %-10s |%n", "BookID", "Book Title", "Book Price");
			System.out.println("\t--------------------------------------------------------------------");

			while (rs.next()) {
			    System.out.printf("\t| %-10d | %-25s | %-10.2f |%n", 
			                      rs.getInt(1), rs.getString(2), rs.getDouble(5));
			}

			System.out.println("\t-------------------------------------------------------------------");

		}
		catch (SQLException e) {
			System.out.println("Something interrupt!!" +e.getMessage());

		}
		//		return	bookList.stream().filter(val->val.getBookAuthor().equalsIgnoreCase(author)).collect(Collectors.toList());
		closeCon();
		st.close();
		rs.close();
	}

	public void filterByPrice(double min, double max) throws SQLException {

		query = "select * from books where price between ? and ? ";

		try {
		con = DBConnection.getConnection();
			st = con.prepareStatement(query);

			st.setDouble(1, max);
			st.setDouble(2, max);
			rs = st.executeQuery();

			System.out.println("\nBooks with Price Between " + min + " And " +max);
			System.out.println("\n\t------------------------------------------------------------------");
			System.out.printf("\t| %-10s | %-25s | %-10s |%n", "BookID", "Book Title", "Book Price");
			System.out.println("\t--------------------------------------------------------------");

			while (rs.next()) {
			    System.out.printf("\t| %-10d | %-25s | %-10.2f |%n", 
			                      rs.getInt(1), rs.getString(2), rs.getDouble(5));
			}

			System.out.println("\t--------------------------------------------------------------");


		} catch (SQLException e) {
			System.out.println("Something interrupt!!" +e.getMessage());
		}
		//		return bookList.stream().filter(val->val.getBookPrice()>=min && val.getBookPrice()<=max).collect(Collectors.toList());
		closeCon();
		st.close();
		rs.close();
	}

	public void sortByPrice2() throws SQLException {

	   query = "SELECT * FROM books ORDER BY price DESC";

	   try {
	      con = DBConnection.getConnection();
				ct = con.createStatement();

			rs = ct.executeQuery(query);

			System.out.println("\t------------- Books Sorted By Price [High To Low] -------------");
			System.out.printf("\t| %-10s | %-25s | %-10s |%n", "BookID", "Book Title", "Book Price");
			System.out.println("\t--------------------------------------------------------------");

			while (rs.next()) {
			    System.out.printf("\t| %-10d | %-25s | %-10.2f |%n", 
			                      rs.getInt(1), rs.getString(2), rs.getDouble(5));
			}

			System.out.println("\t--------------------------------------------------------------");


		} catch (SQLException e) {
			System.out.println("Something interrupt!!" +e.getMessage());
		}
		//		bookList.sort(Comparator.comparingDouble(Book::getBookPrice).reversed());
		//		bookList.forEach(val->System.out.println("\t | Book Name : "+val.getBookTitle() + "\t | Price : " +val.getBookPrice()+" |"));
		closeCon();
		ct.close();
		rs.close();
	}

	public void sortByPrice1() throws SQLException {

		query = "SELECT * FROM books ORDER BY price ASC";

		try {
		
		con = DBConnection.getConnection();
		 ct = con.createStatement();

			rs = ct.executeQuery(query);

			System.out.println("\t------------- Books Sorted By Price [Low To High] -------------");
			System.out.printf("\t| %-10s | %-25s | %-10s |%n", "BookID", "Book Title", "Book Price");
			System.out.println("\t--------------------------------------------------------------");

			while (rs.next()) {
			    System.out.printf("\t| %-10d | %-25s | %-10.2f |%n", 
			                      rs.getInt(1), rs.getString(2), rs.getDouble(5));
			}

			System.out.println("\t--------------------------------------------------------------");

		} catch (SQLException e) {
			System.out.println("Something interrupt!!" +e.getMessage());
		}
		closeCon();
		ct.close();
		rs.close();

		//		bookList.sort(Comparator.comparingDouble ( Book :: getBookPrice));
		//		bookList.forEach(val->System.out.println("\t |  Book Name : "+val.getBookTitle() + "\t | Price : " +val.getBookPrice()+" |"));
	}

	public void sortByTitle() throws SQLException {

		query = "SELECT * FROM books ORDER BY title ASC";

		try {
		 con = DBConnection.getConnection();
			 ct = con.createStatement();

		       rs = ct.executeQuery(query);

		       System.out.println("\t------------------- Books Sorted By Title -------------------");
		       System.out.printf("\t| %-10s | %-25s | %-10s |%n", "BookID", "Book Title", "Book Price");
		       System.out.println("\t--------------------------------------------------------------");

		       while (rs.next()) {
		           System.out.printf("\t| %-10d | %-25s | %-10.2f |%n", 
		                             rs.getInt(1), rs.getString(2), rs.getDouble(5));
		       }

		       System.out.println("\t--------------------------------------------------------------");



		} catch (SQLException e) {
			System.out.println("Something interrupt!!" +e.getMessage());
		}
		closeCon();
		ct.close();
		rs.close();
		//		bookList.sort((s1,s2)->s1.getBookTitle().compareToIgnoreCase(s2.getBookTitle()));
		//		bookList.forEach(val->System.out.println("\t | Book Name : "+val.getBookTitle() + "\t | Price : " +val.getBookPrice()+" |"));
	}


	public boolean searchBookByAuthor(String author) throws SQLException {

		//		for(Book b : bookList) {
		//			if(b.getBookAuthor().equalsIgnoreCase(author)) {
		//				return true;
		//			}
		//		}
		//		return false;
		query = "SELECT * FROM books WHERE author = ?";
		
		try {
		con = DBConnection.getConnection();
			 st =  con.prepareStatement(query);

			st.setString(1, author);

			rs = st.executeQuery();
			if(rs.next()) {
				return true;
			}
		} catch (SQLException e) {
			System.out.println("Something interrupt!!" +e.getMessage());
		}
		closeCon();
		st.close();
		rs.close();
		return false;

	}

	public boolean searchBookByTitle(String title) throws SQLException {

		query = "SELECT * FROM books WHERE title = ?";
		
		try {
		con = DBConnection.getConnection();
		st =  con.prepareStatement(query);

			st.setString(1, title);

			rs = st.executeQuery();
			if(rs.next()) {
				return true;
			}
			else {
				return false;
			}
		} catch (SQLException e) {
			System.out.println("Something interrupt!!" +e.getMessage());
		}
		closeCon();
		st.close();
		rs.close();
		return false;

	}
}
