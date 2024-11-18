package com.weblog.entity;

public class Blogger {
    private String email;
    private String password;
    private String name;
    private String address;

    public Blogger() {
        email = "";
        password = "";
        name = "";
        address = "";
    }

    // Getters

    public String getEmail() { return email; }

    public String getPassword() { return password; }

    public String getName() { return name; }

    public String getAddress() { return address; }


    // Setters

    public void setEmail(String input) { email = input; }

    public void setPassword(String input) { password = input; }

    public void setName(String input) { name = input;}

    public void setAddress(String input) { address = input; }

}
