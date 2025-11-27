import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



public class DBConnection {

	private static final String driver = "com.mysql.cj.jdbc.Driver";
	private static final String dburl = "jdbc:mysql://localhost:3306/book_nest_db?user=root&password=root";
	
	
	public static Connection getConnection() throws SQLException{
		
		Connection connection=null;
		
		try {
			Class.forName(driver);
			connection = DriverManager.getConnection(dburl);
//			System.out.println("Database Connected Successfully.");
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
		    System.out.println("Database connection failed!!");
		}
		
		
		return connection;
	}
	
	
	public static void main(String[] args) throws SQLException {
		DBConnection.getConnection();
	}
	
}
