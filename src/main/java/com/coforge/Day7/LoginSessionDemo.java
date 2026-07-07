package com.coforge.Day7;

import java.io.IOException;

public class LoginSessionDemo {

	public static void validate(String uname,String pwd) {
		
		if(uname.equals("Prince")&&pwd.equals("Prince123")) {
		try(LoginSession session=new LoginSession()){
			
			session.login();
			session.accessPages();
			
		}
		catch(IOException e) {
			e.printStackTrace();
		}
		}
		else
			System.out.println("Invalid credentials,No session");
	}
	
	public static void main(String[] args) {
		
		String uname="Prince", pwd="Prince123";
			validate(uname,pwd);

	}

}