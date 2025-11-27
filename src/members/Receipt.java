package members;

import java.sql.Connection;
import java.sql.*;
import java.sql.SQLException;

import bookMain.Book;
import bookMain.DBConnection;

public class Receipt {

	
	
	public static void generateReceipt(String username, String email, String title) throws SQLException {
		// TODO Auto-generated method stub
	
//		System.out.println("\n\t------------------- Receipt --------------------");
//		System.out.println("\t\t Name \t\t:\t " +username);
//		System.out.println("\t\t Email ID \t:\t "+email);
//		System.out.println("\t\t Book ID \t:\t " +book.getBookID());
//		System.out.println("\t\t Book Title \t:\t " +book.getBookTitle());
//		System.out.println("\t\t Book Author \t:\t " +book.getBookAuthor());
//		System.out.println("\t\t Book Price \t:\t " +book.getBookPrice());
//		System.out.println("\t---------------------------------------------------");
		
		String query = "select * from books where title = ?";
		
		Connection con = DBConnection.getConnection();
		PreparedStatement st = con.prepareStatement(query);
		
		st.setString(1, title);
		
		ResultSet rs = st.executeQuery();
		System.out.println("\n\t------------------- Receipt --------------------");
		System.out.println("\t\t Name \t\t:\t " +username);
		System.out.println("\t\t Email ID \t:\t "+email);
		if(rs.next()) {
			System.out.println("\t\t Book ID \t:\t " +rs.getInt(1));
			System.out.println("\t\t Book Title \t:\t " +rs.getString(2));
			System.out.println("\t\t Book Author \t:\t " +rs.getString(3));
			System.out.println("\t\t No Of Pages \t:\t " +rs.getInt(4));
			System.out.println("\t\t Book Price \t:\t " +rs.getDouble(5));
		}
		System.out.println("\t---------------------------------------------------");
	}

	
}
