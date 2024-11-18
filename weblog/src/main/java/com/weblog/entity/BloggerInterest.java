package com.weblog.entity;

public class BloggerInterest {
    private String email;
    private String interest;

    public BloggerInterest() {
        email = "";
        interest = "";
    }

    // Getters

    public String getEmail() { return email; }

    public String getInterest() { return interest; }

    // Setters

    public void setEmail(String input) { email = input; }

    public void setInterest(String input) { interest = input; }

}
