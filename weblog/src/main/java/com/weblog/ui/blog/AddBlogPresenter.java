package com.weblog.ui.blog;

import java.util.Scanner;
import com.weblog.service.Service;
import com.weblog.ui.views.AddBlogView;
import com.weblog.entity.Blog;

public class AddBlogPresenter {

    private Service service;
    private Scanner scanner;

    public AddBlogPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    public void begin(String userEmail) {
        Blog blog = new Blog();
        AddBlogView addBlogView = new AddBlogView();
        
        blog.setEmail(userEmail);

        addBlogView.createTitle();
        blog.setTitle(scanner.nextLine());

        addBlogView.createBody();
        blog.setBody(scanner.nextLine());

        addBlogView.choosePrivacy();
        blog.setPrivacy(scanner.next());

        blog = service.createBlog(blog);
        addBlogView.confirmationMessage();
    }

}
