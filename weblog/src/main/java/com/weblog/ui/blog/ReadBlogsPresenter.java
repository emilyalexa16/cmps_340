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
        userSelection = getSelectedBlogger();
        String userSelectionEmail = userSelection.getEmail();
        if (service.isValidPair(userSelection, user)) {
            List<Blog> allBlogs = new ArrayList<Blog>();
            allBlogs = service.getAllBlogsOf(userSelectionEmail);
            readBlogsView.listBlogs(allBlogs);
        } else {
            List<Blog> publicBlogs = new ArrayList<Blog>();
            publicBlogs = service.getPublicBlogsOf(userSelectionEmail);
            readBlogsView.listBlogs(publicBlogs);
        }

    }

    public void listAllBloggers() {
        List<Blogger> bloggers = new ArrayList<Blogger>();
        bloggers = service.getAllBloggers();
        ListAllBloggersView listAllBloggersView = new ListAllBloggersView(bloggers);
        listAllBloggersView.display();
    }

    public Blogger getSelectedBlogger() {
        String input = scanner.nextLine();
        String cleanedInput = input.replaceAll(" ", "");
        Blogger blogger = new Blogger();
        blogger = service.getBlogger(cleanedInput);
        return blogger;
    }

}
