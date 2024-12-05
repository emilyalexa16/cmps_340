package com.weblog.ui.views;

public class AddBlogView {

    public AddBlogView() { }

    public void createTitle() { System.out.print("Create your blog title: "); }

    public void createBody() { System.out.print("Create the body of your blog: "); }

    public void choosePrivacy() { System.out.print("Make this blog private? [Y/N] "); }

    public void confirmationMessage() { System.out.println("Blog created!"); }
}
