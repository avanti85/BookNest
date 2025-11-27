package bookMain;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class EmailService {

	private final static String senderMail="dahibhateavanti@gmail.com";
	private final static String senderPass="qtsj odll kagm kpee";
	
	public static void sendEmail(String name, String email, String title) throws SQLException {
		// TODO Auto-generated method stub
		
		String query = "select * from books where title=?";
		Connection con = DBConnection.getConnection();
		PreparedStatement st = con.prepareStatement(query);
		
		st.setString(1, title);
		
		ResultSet rs = st.executeQuery();
		
		if(rs.next()) {
		 String subject="Your Book Purchase Was Successful!";
         String body="Hello "+name+","+ "\n\nThank you for your purchase! \n"
         		+ "We’re excited to let you know that your order has been successfully placed." 
        		 + "\n\nOrder Details:- "
        		 + "\n Book ID: "+ rs.getInt(1) +"\n Book Title : " + rs.getString("title")+ "\n Price : " +rs.getDouble(5)
        		 + "\n\nThank you for choosing BookNest — happy reading!"
        		 + "\n\nIf you have any questions or need help, feel free to reach out to us at [" +senderMail +"] .";
        		
         
         Properties properties=new Properties();


         properties.put("mail.smtp.auth", "true");


         properties.put("mail.smtp.host", "smtp.gmail.com");


         properties.put("mail.smtp.port", "587");


         properties.put("mail.smtp.starttls.enable", "true");


         Session session=Session.getInstance(properties,new Authenticator() {


         @Override


         protected PasswordAuthentication getPasswordAuthentication() {


         return new PasswordAuthentication(senderMail, senderPass);


         }


         });

         Message message =new MimeMessage(session);


         try {


         message.setFrom(new InternetAddress(senderMail));


         message.setRecipient(Message.RecipientType.TO, new InternetAddress(email));


         message.setSubject(subject);


         message.setText(body);

         Transport.send(message);


         System.out.println("mail sent to "+email+" .......");


         } catch (MessagingException e) {


         System.out.println("Some issues occured");


         e.printStackTrace();


         }

	}

	}
}
