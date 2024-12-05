package com.weblog.entity;

public class Blog {
    private int id;
    private String title;
    private String body;
    private boolean is_private;
    private String dateTime;
    private String email;
    private String blogger_name;

    public Blog() {}

    public Blog(int id, String title, String body, boolean is_private, String dateTime, String email, String blogger_name) {
        this.id = id;
        this.title = title;
        this.body = body;
        this.is_private = is_private;
        this.dateTime = dateTime;
        this.email = email;
        this.blogger_name = blogger_name;
    }

    // Getters

    public int getId() { return id; }

    public String getTitle() { return title; }

    public String getBody() { return body; }

    public boolean getPrivacy() { return is_private; }

    public String getDateTime() { return dateTime; }

    public String getEmail() { return email; }

    public String getBloggerName() { return blogger_name; }

    // Setters

    public void setId(int input) { id = input; }

    public void setTitle(String input) { title = input; }

    public void setBody(String input) { body = input; }

    //! decide on boolean or string if boolean change to this.is_private = input
    //! if string accoutn for Y, N, t, or f
    public void setPrivacy(String input) {
        if (input.equals("Y") || input.equals("t")) { this.is_private = true; }
        else if (input.equals("N") || input.equals("f")) { this.is_private = false; }
        else { System.out.println("From Blog.java: please enter 'Y', or 'N'"); }
    }

    public void setDateTime(String input) { dateTime = input; }

    public void setEmail(String input) { email = input; }

    public void setBloggerName(String input) { blogger_name = input; }
}
