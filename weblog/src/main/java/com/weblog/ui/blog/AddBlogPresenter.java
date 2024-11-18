package com.weblog.ui.blog;

import java.util.Scanner;
import com.weblog.service.Service;
import com.weblog.entity.Blog;

public class AddBlogPresenter {

    private Service service;

    public AddBlogPresenter(Service service) {
        this.service = service;
    }

    public void begin() {
        Blog blog = new Blog();
        Scanner scanner = new Scanner(System.in);
        scanner.useDelimiter("\n");

        System.out.print("Enter your email: ");
        blog.setEmail(scanner.next());
        System.out.print("Create a blog title: ");
        blog.setTitle(scanner.next());
        System.out.print("Create the body of your blog: ");
        blog.setBody(scanner.next());
        System.out.print("Make this blog private? [Y/N] ");
        blog.setPrivacy(scanner.next());
        scanner.close();

        blog = service.createBlog(blog);
        System.out.println("Blog created!");
    }
}
