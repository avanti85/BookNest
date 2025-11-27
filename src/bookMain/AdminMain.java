package bookMain;

import java.util.Scanner;
import java.sql.*;
public class AdminMain implements AdminServices{

	private static Scanner sc = new Scanner(System.in);

	private final static String userName="avanti85";
	private final static String passWord="1234";

	public String acceptDetails() {

		System.out.println("Enter Name : ");
		String name = sc.next();
		//	System.out.println("Enter Mobile Number : ");
		//	long mobileno = sc.nextLong();
		//	System.out.println("Enter City : ");
		//	String city = sc.next();
		//	System.out.println("Enter Pincode : ");
		//	long pincode = sc.nextLong()' 

		return name;
	}

	public boolean authenticate(String uname, String pw) {

        String query = "select * from admin where username=? and password=?";
        
        try {
			Connection con = DBConnection.getConnection();
			PreparedStatement st = con.prepareStatement(query);
			
			st.setString(1,uname);
			st.setString(2, pw);
			
			try(ResultSet rs = st.executeQuery()){
				return rs.next();
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        return false;
//		if(userName.equalsIgnoreCase(uname) && passWord.equalsIgnoreCase(pw)) {
//			return true;
//		}
//		return false;

	}
}
