
package bookMain;

import java.sql.SQLException;
import java.util.Scanner;

public class BookMain {
 private static Scanner sc = new Scanner (System.in);
 
	public static void main(String[] args) throws BookNotFoundException, SQLException   {

		BookMenu.globalLibrary();

		System.out.println("\n======================================================================");
		System.out.println("\n             |           Welcome to Booknest       |                 \n");
        System.out.println("=======================================================================");
		boolean flag=true;
		
		do {
			System.out.println("--------------------------------------------------------------------");
		System.out.println("\t\t\t 1 :- Admin Login.");
		System.out.println("\t\t\t 2 :- User Portal.");
		System.out.println("\t\t\t 3 :- Exit.");
		System.out.println("------------------------------------------------------------------------");
		int ch=sc.nextInt();

		switch(ch) {
		case 1->{
			BookMenu.adminLogin();
		}
		
		case 2->{
			
			BookMenu.userRegister();
		}
		
		case 3->{
			System.out.println("======================= Thank You Avanti ========================");
			flag=false;
		}
		default -> System.out.println("GoodBye !!");
		}
		}while(flag);

	}
	
	

}		


