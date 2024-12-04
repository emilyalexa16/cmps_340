package com.weblog.ui.blogger;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.weblog.service.Service;
import com.weblog.entity.Blogger;
import com.weblog.ui.views.ListAllBloggersView;
import com.weblog.ui.views.AddReadersView;

public class AddReadersPresenter {
    
    private Service service;
    private Scanner scanner;
    AddReadersView addReadersView = new AddReadersView();

    public AddReadersPresenter(Service service, Scanner scanner) { 
        this.service = service;
        this.scanner = scanner;
    }

    public void begin(String email) {
        Blogger user = new Blogger();
        user = service.getBlogger(email);

        listAllBloggers();
        addReadersView.selectBloggers();
        setReaders(user);
        addReadersView.confirmationMessage();
    }

    public void listAllBloggers() {
        List<Blogger> bloggers = new ArrayList<Blogger>();
        bloggers = service.getAllBloggers();
        ListAllBloggersView view = new ListAllBloggersView(bloggers);
        view.display();
    }

    public void setReaders(Blogger user) {
        String input = scanner.nextLine();
        String cleanedInput = input.replaceAll(" ", "");
        String[] readerEmails = cleanedInput.split(",");
        for (String readerEmail : readerEmails) {
            Blogger blogger = new Blogger();
            blogger = service.getBlogger(readerEmail);
            blogger.setReaderOf(user);
        }
    }
}
