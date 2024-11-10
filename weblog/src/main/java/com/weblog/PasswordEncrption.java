package com.weblog;

import java.util.Scanner;

// BCryptPasswordEncoder will be used to encode password and 
// authenticate the user when they log in. 
// https://docs.spring.io/spring-security/site/docs/current/api/org/springframework/security/crypto/bcrypt/BCryptPasswordEncoder.html#%3Cinit%3E(int)
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;


public class PasswordEncrption {
	public static void main(String[] args) {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(14);
		
		System.out.println("Register pswd: ");
		Scanner kb = new Scanner(System.in);
		String plainTextPswd = kb.nextLine();

		// encode the password to an ASCII string of 60 characters. 
		String encodedPswd = encoder.encode(plainTextPswd);
		System.out.println("plain text password: " + plainTextPswd);
		System.out.println("Encrpted password: " + encodedPswd);
		
		// the password entered for login
		// You can change it to a different string to fail authentication
		System.out.println("Login pswd: ");
		String loginPassword = kb.nextLine();
		// check the login password matches the saved password. 
		boolean result = encoder.matches(loginPassword, encodedPswd);

		if (result) {
			System.out.println("-----Authenticated!");
		}
		else {
			System.out.println("-----Failed!");
		}
		kb.close();
	}
}

