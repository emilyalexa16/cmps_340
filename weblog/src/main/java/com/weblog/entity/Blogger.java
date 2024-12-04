package com.weblog.entity;

import java.util.List;
import java.util.ArrayList;

public class Blogger {
    private String email;
    private String password;
    private String name;
    private String address;
    private List<BloggerInterest> interests;
    private boolean isReaderOf;

    public Blogger() {
        email = "";
        password = "";
        name = "";
        address = "";
        interests = new ArrayList<BloggerInterest>();
        isReaderOf = false;
    }

    // Getters

    public String getEmail() { return email; }

    public String getPassword() { return password; }

    public String getName() { return name; }

    public String getAddress() { return address; }

    public List<BloggerInterest> getInterests() { return interests; }

    public boolean isReaderOf(Blogger blogger) { return isReaderOf; }


    // Setters

    public void setEmail(String input) { email = input; }

    public void setPassword(String input) { password = input; }

    public void setName(String input) { name = input;}

    public void setAddress(String input) { address = input; }

    public void setInterests(List<BloggerInterest> input) { interests = input; }

    public void setReaderOf(Blogger blogger) { isReaderOf = true; }

}
