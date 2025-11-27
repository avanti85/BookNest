package members;

import java.util.ArrayList;
import java.util.List;

public class User {

	private String name;
	private String pass;
	private String email;
	private String mobile;
	
	public User(String name, String pass,String email,String mobile) {
		super();
		this.name = name;
     	this.pass = pass;
     	this.email = email;
     	this.mobile=mobile;
     	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	
	public String getPass() {
		return pass;
	}

	public void setPass(String pass) {
		this.pass = pass;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	
}
