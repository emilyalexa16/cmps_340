package com.weblog.ui.views;

import java.util.List;
import com.weblog.entity.Blog;

public class ListAllBlogsView {

    private List<Blog> blogs;

    public ListAllBlogsView(List<Blog> blogs) {
        this.blogs = blogs;
    }

    public void display() {
        System.out.println();
        for (Blog blog : blogs) {
            System.out.println("Id: " + blog.getId());
            System.out.println("Title: " + blog.getTitle());
            System.out.println("Body: " + blog.getBody());
            printPrivacy(blog);
            System.out.println("Date/Time: "+ blog.getDateTime());
            System.out.println("Blogger Name: " + blog.getBloggerName());
            System.out.println();
        }
    }

    public void printPrivacy(Blog blog) {
        System.out.print("Public or Private: ");
        if (blog.getPrivacy() == true) { System.out.println("Private"); }
        else { System.out.println("Public"); }
    }
}
