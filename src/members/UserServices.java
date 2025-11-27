package members;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import bookMain.Book;
import bookMain.DBConnection;

public class UserServices{
	
	private String username;
	private String userpass;
    private String email;
    private String mobile;
    
	private Scanner sc = new Scanner(System.in);
	private static Book book;
	
    private Map<String, User> users= new HashMap<String, User>();
//    private List<Book> books;
    
	public UserServices() {

		users = new HashMap<String, User>();
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}
	
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}


	public void getUsers() {
//		if(users.isEmpty())
//		{
//			System.out.println("List is empty..");
//		}
//		else {
//			System.out.println("--------------------- Our Users ---------------------");
//			 users.forEach((key,val)->System.out.println("| Username -> " +key+ "| Email ->" +val.getEmail() +" | Mobile ->" +val.getMobile() +" |"));
//		    System.out.println("-----------------------------------------------------");
//		}
		
		String query = "SELECT * FROM users";
		
		try(Connection con = DBConnection.getConnection();
				Statement st = con.createStatement()) {
			
			ResultSet rs = st.executeQuery(query);
			
			System.out.println("┌──────────────────────────┬──────────────────────────────┬──────────────────────────────┐");
			System.out.printf ("│ %-20s │ %-28s │ %-26s │%n", "UserName", "Email", "Mobile");
			System.out.println("├──────────────────────────┼──────────────────────────────┼──────────────────────────────┤");

			while (rs.next()) {
			    System.out.printf("│ %-20s │ %-28s │ %-26s │%n",
			            rs.getString(1),  // UserName
			            rs.getString(3),  // Email
			            rs.getString(4)); // Mobile
			}

			System.out.println("└──────────────────────────┴──────────────────────────────┴──────────────────────────────┘");

//			System.out.println("------------------------------ Our Users --------------------------");
//			System.out.println("-------------------------------------------------------------------");
//			System.out.println("|\t UserName \t\t|\t\t Email \t\t|\t Mobile \t\t|\t");
//			System.out.println("-------------------------------------------------------------------");
//			while(rs.next()) {
//				System.out.println("|\t "+rs.getString(1) + " \t\t|\t\t " +rs.getString(3) +" \t\t\t|\t "+ rs.getString(4)+" \t\t|");
//			}
//			System.out.println("-------------------------------------------------------------------");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}


	public void setUsers(Map<String, User> users) {
		this.users = users;
	}


	public void registerUser() {

		System.out.println("Enter Username : ");
		 username = sc.next();
		System.out.println("Enter Password : ");
		 userpass = sc.next();
		System.out.println("Enter Valid Email ID : ");
	    email = sc.next();
        System.out.println("Enter Mobile Number : ");
        mobile = sc.next();
        
       new User(username, userpass, email, mobile);
//        users.put(username, new User(username, userpass, email,mobile));
        
       
        String query = "Insert into users (name,password,email,mobile) values (?,?,?,?)";
		try ( Connection con = DBConnection.getConnection();
				PreparedStatement st = con.prepareStatement(query);){

			st.setString(1,username);
			st.setString(2, userpass);
			st.setString(3, email);
			st.setString(4, mobile);
			
			st.executeUpdate();


		} catch (SQLException e) {

			e.printStackTrace();
		}

	}
	
	public boolean userLogin() {
		
		System.out.println("\t || Welcome, " +username+" ||");
		System.out.println("Enter UserName : ");
	    String uname = sc.next();
		System.out.println("Enter Password : ");
	    String pass = sc.next();
	    
		if(username.equalsIgnoreCase(uname) && userpass.equalsIgnoreCase(pass)) {
			
			System.out.println("\t Login Successfully..\n");
			return true;
		}
		else {
			return false;
		}
	}
	

	public boolean buyBook(String title) throws SQLException {
		
		
		String query ="select * from books where title=?";
		
		Connection con=DBConnection.getConnection();
		
		PreparedStatement st = con.prepareStatement(query);
		
		 st.setString(1, title);
		 
		ResultSet rs = st.executeQuery();
		
		
		System.out.println("Enter Amount : ");
		double amt=sc.nextDouble();
		
		if(rs.next()) {
		if(amt!=rs.getDouble(5)) {
			System.out.println("Amount should be exactly " +rs.getDouble(5)+ " /-");
			return false;
		}
		
		else if(amt==rs.getDouble(5)) {
			
			System.out.println("Wait a minute...Processing payment.....");
			try {
				Thread.sleep(4000);
			} catch (InterruptedException e) {
				System.out.println("Something interrupt!!" +e.getMessage());
				}
			
			System.out.println("Payment Done.." +amt +" /-");
			 System.out.println("\t  Purchase successful! " +"\n\t Thank You !!");
			 return true;
			
		} else {
			System.out.println("Invalid Amount!!");
			return false;
		}
		}
		return false;
	}
		
}
