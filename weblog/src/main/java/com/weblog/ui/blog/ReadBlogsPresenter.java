package com.weblog.ui.blog;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.weblog.service.Service;
import com.weblog.entity.Blog;
import com.weblog.entity.Blogger;
import com.weblog.ui.views.ListAllBloggersView;
import com.weblog.ui.views.ReadBlogsView;

public class ReadBlogsPresenter {
    
    private Service service;
    private Scanner scanner;
    private ReadBlogsView readBlogsView = new ReadBlogsView();

    public ReadBlogsPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
     }

    public void begin(String email) {
        Blogger user = new Blogger();
        user = service.getBlogger(email);
        Blogger userSelection = new Blogger();

        listAllBloggers();
        readBlogsView.selectBlogger();
        userSelection = selectedBlogger();
        String userSelectionEmail = userSelection.getEmail();
        if (service.isValidPair(userSelection, user)) {
            List<Blog> allBlogs = new ArrayList<Blog>();
            allBlogs = service.getAllBlogsOf(userSelectionEmail);
            listBlogs(allBlogs);
        } else {
            List<Blog> publicBlogs = new ArrayList<Blog>();
            publicBlogs = service.getPublicBlogsOf(userSelectionEmail);
            listBlogs(publicBlogs);
        }

    }

    public void listAllBloggers() {
        List<Blogger> bloggers = new ArrayList<Blogger>();
        bloggers = service.getAllBloggers();
        ListAllBloggersView view = new ListAllBloggersView(bloggers);
        view.display();
    }

    public void listBlogs(List<Blog> blogs) {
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

    public Blogger selectedBlogger() {
        String input = scanner.nextLine();
        String cleanedInput = input.replaceAll(" ", "");
        Blogger blogger = new Blogger();
        blogger = service.getBlogger(cleanedInput);
        return blogger;
    }

}
