package com.weblog.ui;

import java.util.Scanner;
import com.weblog.service.Service;
import com.weblog.ui.blog.AddBlogPresenter;
import com.weblog.ui.blog.ListAllBlogsPresenter;
import com.weblog.ui.blogger.AddBloggerPresenter;
import com.weblog.ui.blogger.ListAllBloggersPresenter;

public class MainPresenter {
    private MainView mainView;
    private Service service;
    private Scanner scanner = new Scanner(System.in);

    // Blog presenters
    private AddBlogPresenter addBlogPresenter;
    private ListAllBlogsPresenter listAllBlogsPresenter;

    // Blogger presenters
    private AddBloggerPresenter addBloggerPresenter;
    private ListAllBloggersPresenter listAllBloggersPresenter;

    public MainPresenter(Service service) {
        this.service = service;
        mainView = new MainView();
    }

    public void begin() {
        int choice = -1;
        String message = "Please choose an option:";
        while (choice != 5) {
            mainView.display(message);
            choice = mainView.getUserChoice();
            switch (choice) {
                case 1:
                    getAddBloggerPresenter().begin();
                    break;
                case 2:
                    getListAllBloggersPresenter().begin();
                    break;
                case 3:
                    getAddBlogPresenter().begin();
                    break;
                case 4:
                    getListAllBlogsPresenter().begin();
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Invalid selection. Select a number from 1-5.");
            }
        }
        scanner.close();
    }

    private AddBloggerPresenter getAddBloggerPresenter() {
        if (addBloggerPresenter == null) {
            addBloggerPresenter = new AddBloggerPresenter(service, scanner);
        }
        return addBloggerPresenter;
    }

    private ListAllBloggersPresenter getListAllBloggersPresenter() {
        if (listAllBloggersPresenter == null) {
            listAllBloggersPresenter = new ListAllBloggersPresenter(service);
        }
        return listAllBloggersPresenter;
    }
    
    private AddBlogPresenter getAddBlogPresenter() {
        if (addBlogPresenter == null) {
            addBlogPresenter = new AddBlogPresenter(service, scanner);
        }
        return addBlogPresenter;
    }

    private ListAllBlogsPresenter getListAllBlogsPresenter() {
        if (listAllBlogsPresenter == null) {
            listAllBlogsPresenter = new ListAllBlogsPresenter(service);
        }
        return listAllBlogsPresenter;
    }
}
