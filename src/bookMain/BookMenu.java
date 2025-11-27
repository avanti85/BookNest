package bookMain;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import members.Receipt;
import members.UserServices;

public class BookMenu {

	private static BookService service = new BookService();
	private static Scanner sc = new Scanner (System.in);
	private static List<Book> books = new ArrayList<Book>();//dummy list for global storage..
	private static UserServices user = new UserServices();
	private static Book book;
    private static AdminMain admin = new AdminMain();
    
	public static void globalLibrary() {

		books.add(new Book("atomichabits","james",200,300, 0));
		books.add(new Book("ikigai","hector",100,250,0));
		books.add(new Book("startswithus","colleen",230,500,0));
		books.add(new Book("theenemy","sarah adams",150,400,0));
		books.add(new Book("strangers","shrijeet",200,300,0));
		books.add(new Book("goodtobetrue","prajkta",140,400,0));
		books.add(new Book("endswithus","colleen",230,500,0));
	}

	public static void userRegister() {
		
		System.out.println("Hey! \n\t New to this site ? [yes/no]");
		String acc = sc.next();
		
		if(acc.equalsIgnoreCase("yes")) {
			
		System.out.println("------------->> Customer Registration Form <<-------------");
		user.registerUser();
		
		
		System.out.println("Wait a minute..Redirecting to Login Page..");
		 
		try {
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
		
		boolean b = user.userLogin();
		
		if(b){
			try {
				UserMenu();
			} catch (Exception e) {
				System.out.println("Something interrupt!!" +e.getMessage());
			}
		}
		else {
			System.out.println("Invalid Credentials!!");
		}
		
	}
 
	public static void adminLogin() throws BookNotFoundException, SQLException{
		
		System.out.println("------------>> Admin Login <<------------");
		String name = admin.acceptDetails();

		System.out.println("\t\t || Hello "+name +" ||");

		System.out.println("Enter Username : ");
		String uname = sc.next();
		System.out.println("Enter Password : ");
		String pw = sc.next();

		if(admin.authenticate(uname,pw)) {
			System.out.println("\t\tAccess Granted...");
			AdminMenu();
		}
		else {
			System.out.println("Invalid Credentials..\nPlease Try Again !");
		}
	}

	public static void UserMenu() throws SQLException{

		boolean flag=true;
		do {
			System.out.println("\n-----------------------> User Menu <-------------------------");
			System.out.println("\t\t1. View All Books.");
			System.out.println("\t\t2. Search By Title.");
			System.out.println("\t\t3. Search By Author.");
			System.out.println("\t\t4. Buy Book.");
			System.out.println("\t\t5. Exit.");
			System.out.println("--------------------------------------------------------------");

			System.out.println("What do you want to do ??");
			int ch=sc.nextInt();

			switch(ch) {
  
			//view all book
			case 1->{
				
				service.displayAllBooks();
//				books.forEach(val->System.out.println("| Book Title : " + val.getBookTitle() +"\t | Book Author :" +val.getBookAuthor() +"\t | Book Price : " +val.getBookPrice()));
			   
			}
			
			//search by title
//			
			case 2 -> {
			    System.out.println("Enter Book Title : ");
			    String title = sc.next();

			    try {
			        boolean found = service.searchBookByTitle(title);
			        if (found) {
			            System.out.println(title + " found successfully!");
			            service.displayBook(title);
			        } else {
			            throw new BookNotFoundException("Error :- Book Not Found!!!");
			        }
			    } catch (Exception e) {
			    	System.out.println("Something interrupt!!" +e.getMessage());
			    }
			}

			//search by author
			case 3->{
				System.out.println("Enter Book Author : ");
				String author = sc.next();
				
				try {
				boolean b = service.searchBookByAuthor(author);

				if(b) {
					
					System.out.println("Book written by " +author+" found successfully.");
				}
				else {
					throw new BookNotFoundException("Error :- Book Not Found!!!");
				}
				}catch (Exception e) {
					System.out.println("Something interrupt!!" +e.getMessage());
				}
			}

		
			case 4 -> {
			    System.out.println("Enter Book Title : ");
			    String title = sc.next();

			    try {
//			        Book book = findBookByTitle(title);
                    boolean b = service.searchBookByTitle(title);
                    
			        if (b) {
			        	service.displayBook(title);
			            service.decreaseQuantity(title); 
			            
//			            System.out.println("Book Title : " + book.getBookTitle() + " -> Book Price : " + book.getBookPrice());
			           boolean buy = user.buyBook(title);
			            
			           if(buy) {
			            System.out.println("Generating receipt...");
			            Thread.sleep(4000);
			            
			            Receipt.generateReceipt(user.getUsername(), user.getEmail(), title);
			            
			            
			        	System.out.println("Sending Email...");
			        	Thread.sleep(5000);
			        	
			        	EmailService.sendEmail(user.getUsername(),user.getEmail(),title);
			           }
			           
			        } else {
			            throw new BookNotFoundException("Error :- Book Not Found!!!");
			        }

			    } catch (BooksOutOfStockException e) {
			    	System.out.println("Something interrupt!!" +e.getMessage());
			    } catch (BookNotFoundException e) {
			    	System.out.println("Something interrupt!!" +e.getMessage()); 
			    } catch (Exception e) {
			        System.out.println("Unexpected error: " + e.getMessage());
			    }
			}

			
			case 5->{
				flag=false;
				System.out.println("=============================== THANK YOU ================================");
			}
			
			}
		}while(flag);
	}

	public static void AdminMenu() throws BookNotFoundException, SQLException {

		boolean flag=true;

		do {
			System.out.println("\n---------------------> Admin Menu <----------------------");
			System.out.println("\t\t1. Add Book.");
			System.out.println("\t\t2. Remove Book.");
			System.out.println("\t\t3. Update Book.");
			System.out.println("\t\t4. View Book.");
			System.out.println("\t\t5. View All Books.");
			System.out.println("\t\t6. View All Users.");//view users
			System.out.println("\t\t7. Filter:");
			System.out.println("\t\t8. Sort:");			
			System.out.println("\t\t9. Exit.");
			System.out.println("---------------------------------------------------------");

			
			System.out.println("What do you want to do ??");
			int ch=sc.nextInt();

			switch(ch) {

			//add book
			case 1->{
				dummyLib();
				
				System.out.println("Enter Book Title : ");
				String title = sc.next();
                
				
				
				boolean b = service.searchBookByTitle(title);
				
				if(b)
				{
				  System.out.println("Ohh We have similar book...\t Wait just increasing quantity...");
				  service.increaseQuantity(title);
				}
				
				else {
					System.out.println("Enter Author : ");
					String author = sc.next();
					
					System.out.println("Enter No_Of_Pages : ");
					int no_of_pages = sc.nextInt();
					
					System.out.println("Enter price : ");
					double price= sc.nextDouble();
					
					System.out.println("Enter Quantity : ");
					int qty = sc.nextInt();
					
				service.addBook(new Book(title, author, no_of_pages,price,qty));
				}
//				try {
//				Book book = findBookByTitle(title);
//				
//				if(book!=null) {
//					service.addBook(book);
//				}
//				else {
//					throw new BookNotFoundException("Error :- Book Not Found!!!");
//				}}catch (Exception e) {
//					// TODO: handle exception
//				}
			}

			//remove book
			case 2->{
				
				service.displayAllBooks();
				
				System.out.println("Enter Book Title to Remove : ");
				String title = sc.next();

				boolean b = service.searchBookByTitle(title);
				
				if(b) {
				service.removeBook(title);
				}
				else {
					throw new BookNotFoundException("Error :- Book Not Found!!");
				}
				
//				try {
//				Book book = findBookByTitle(title);
//
//				if(book!=null) {
//					service.removeBook(book);
//					book.decreaseQuantity();
//				}
//				else {
//					throw new BookNotFoundException("Error :- Book Not Found!!!");
//				}}catch (Exception e) {
//					// TODO: handle exception
//				}
			}

			//update book
			case 3->{
				
				System.out.println("Enter Book Title : ");
				String title = sc.next();

                boolean b = service.searchBookByTitle(title);
				
				if(b) {
					System.out.println("Enter New Price : ");
					double price=sc.nextDouble();
					
					service.updateBook(price, title);
				}
				else {
					throw new BookNotFoundException("Error :- Book Not Found!!");
				}
				
				
//				try {
//				Book book = findBookByTitle(title);
//
//				if(book!=null) {
//					service.updateBook(price,title);
////					service.displayBook(book);
//				}
//				else {
//					throw new BookNotFoundException("Error :- Book Not Found!!!");
//				}}catch (Exception e) {
//					// TODO: handle exception
//				}

			}

			
			//display single book
			case 4->{
			
				System.out.println("Enter Book Title : ");
				String title = sc.next();

				service.displayBook(title);
//				try {
//				Book book = findBookByTitle(title);
//
//				if(book!=null) {
//					service.displayBook(book);
//				}
//				else {
//					throw new BookNotFoundException("Error :- Book Not Found!!!");
//				}}catch (Exception e) {
//					// TODO: handle exception
//				}
			}

			//display all book
			case 5->{
//				books.forEach(val->System.out.println(" Book Title : "+val.getBookTitle() + "| Author : "+ val.getBookAuthor()+ "| Price : " +val.getBookPrice()));
			   
				service.displayAllBooks();
				
			}

			case 6->{
				
				user.getUsers();
			}
			
		
			case 7->{
				System.out.println("Filter ? Filter by What ????");
				System.out.println("\n\t1:- Filter By Author.");
				System.out.println("\t2:- Filter By Price.");
	
				int ch1 = sc.nextInt();
				
				if(ch1==1) {
					
					//filter by author - how many books written by author
					System.out.println("Enter Author Name : ");
					String author = sc.next();

					boolean b = service.searchBookByAuthor(author);
					
					if(b) {
					service.filterByAuthor(author);
					}
					else {
						throw new BookNotFoundException("Error :- Book Not Found!!!");
					}
				}else if(ch1==2){
					
					//filter by price - between..
					System.out.println("Enter Minimum Price : ");
					double min = sc.nextDouble();
					System.out.println("Enter Maximum Price : ");
					double max = sc.nextDouble();

					service.filterByPrice(min, max);
				}
				else {
					System.out.println("Umm Umm");
				}
				
			}

			//sort
			case 8->{
				System.out.println("Which sorting method you want to use ??");
				System.out.println("\n\t1:- Sort By Price.[Low To High]");
				System.out.println("\t2:- Sort By Price. [High To Low]");
				System.out.println("\t3:- Sort By Title.");
				int choice = sc.nextInt();
				
				switch(choice) {
				
				case 1->{
					service.sortByPrice1();
				}
				case 2->{
					service.sortByPrice2();
				}
				case 3->{
					
					service.sortByTitle();
				}
				
				}
				
			}
			case 9->{
				flag=false;
				System.out.println("================================ THANK YOU ================================");
			}
			}

		}while(flag);

	}

	private static void dummyLib() {
		// TODO Auto-generated method stub
		System.out.println(".................. Some Recommendated Books ...................");
		books.forEach(val->System.out.println(" | Book -> " + val.getBookTitle() + "\t | Written By -> " +val.getBookAuthor() +" \t|"));
		System.out.println(".............................................................. ");

	}

//	public static Book findBookByTitle(String title) {
//		for(Book b : books) {
//			if(b.getBookTitle().equalsIgnoreCase(title)) {
//				return b;
//			}
//		}
//		return null;
//	}
	
	
}
