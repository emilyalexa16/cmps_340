package com.weblog.entity;

public class Reader {
    
    private String blogger_email;
    private String follower_email;

    public Reader() {
        blogger_email = "";
        follower_email = "";
    }

    // Getters

    public String getBloggerEmail() { return blogger_email; }

    public String getFollowerEmail() { return follower_email; }

    // Setters

    public void setBloggerEmail(String input) { blogger_email = input; }

    public void setFollowerEmail(String input) { follower_email = input; }

}
