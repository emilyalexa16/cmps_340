package com.weblog.ui.views;

public class LoginBloggerView {
    
    public LoginBloggerView() { }

    public void mainMenu() {
        System.out.println();
        System.out.println("1: Login as an existing blogger");
        System.out.println("2: Register as a new blogger");
        System.out.println("3: Exit");
        System.out.print("Please choose an option, 1-3: ");
    }

    public void enterEmail() { System.out.print("Enter your email: "); }

    public void enterPassword() { System.out.print("Enter your password: "); }

    public void successMessage() { System.out.println("Login successful!"); }

    public void failureMessage() { System.out.println("Invalid username and/or password. Try again."); }
}
