package com.weblog.ui.blog;

import java.util.Scanner;
import com.weblog.service.Service;
import com.weblog.entity.Blog;

public class AddBlogPresenter {

    private Service service;
    private Scanner scanner;

    public AddBlogPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    public void begin() {
        Blog blog = new Blog();

        System.out.print("Enter your email: ");
        blog.setEmail(scanner.nextLine());

        System.out.print("Create a blog title: ");
        blog.setTitle(scanner.nextLine());

        System.out.print("Create the body of your blog: ");
        blog.setBody(scanner.nextLine());

        System.out.print("Make this blog private? [Y/N] ");
        blog.setPrivacy(scanner.next());

        blog = service.createBlog(blog);
        System.out.println("Blog created!");
    }
}
