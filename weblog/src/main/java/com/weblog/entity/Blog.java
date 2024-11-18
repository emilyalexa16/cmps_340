package com.weblog.entity;

public class Blog {
    private int id;
    private String title;
    private String body;
    private boolean is_private;
    private String dateTime;
    private String email;

    public Blog() {
        id = 0;
        title = "";
        body = "";
        is_private = true;
        dateTime = "";
        email = "";
    }

    // Getters

    public int getId() { return id; }

    public String getTitle() { return title; }

    public String getBody() { return body; }

    public boolean getPrivacy() { return is_private; }

    public String getDateTime() { return dateTime; }

    public String getEmail() { return email; }

    // Setters

    public void setId(int input) { id = input; }

    public void setTitle(String input) { title = input; }

    public void setBody(String input) { body = input; }

    public void setPrivacy(String input) {
        if (input.equals("Y")) { is_private = true; }
        else if (input.equals("N")) { is_private = false; }
    }

    public void setDateTime(String input) { dateTime = input; }

    public void setEmail(String input) { email = input; }

}
