package com.weblog.ui;

import java.util.Scanner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.weblog.service.Service;
import com.weblog.ui.blog.AddBlogPresenter;
import com.weblog.ui.blog.ListAllBlogsPresenter;
import com.weblog.ui.blog.ReadBlogsPresenter;
import com.weblog.ui.blogger.LoginBloggerPresenter;
import com.weblog.ui.blogger.RegisterBloggerPresenter;
import com.weblog.ui.blogger.ListAllBloggersPresenter;
import com.weblog.ui.blogger.AddReadersPresenter;
import com.weblog.ui.views.InvalidSelectionView;

public class MainPresenter {
    private MainView mainView;
    private Service service;
    private Scanner scanner = new Scanner(System.in);
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(14);

    // Blog presenters
    private AddBlogPresenter addBlogPresenter;
    private ListAllBlogsPresenter listAllBlogsPresenter;
    private ReadBlogsPresenter readBlogsPresenter;

    // Blogger presenters
    private LoginBloggerPresenter loginBloggerPresenter;
    private RegisterBloggerPresenter registerBloggerPresenter;
    private ListAllBloggersPresenter listAllBloggersPresenter;
    private AddReadersPresenter addReadersPresenter;

    public MainPresenter(Service service) {
        this.service = service;
        mainView = new MainView();
    }

    public void begin() {
        int choice = -1;
        while (choice != 3) {
            mainView.displayBeforeLogin(scanner);
            choice = mainView.getUserChoice();
            switch (choice) {
                case 1:
                    getLoginBloggerPresenter().begin();
                    if (getLoginBloggerPresenter().loginSuccessful() == true) {
                        String userEmail = getLoginBloggerPresenter().getEmail();
                        mainMenu(userEmail);
                    }
                    break;
                case 2:
                    String userEmail = getRegisterBloggerPresenter().begin();
                    mainMenu(userEmail);
                    break;
                case 3:
                    break;
                default:
                    InvalidSelectionView invalidSelectionView = new InvalidSelectionView();
                    String message = "Select a number from 1-3.";
                    invalidSelectionView.display(message);
            }
        }
        scanner.close();
    }

    public void mainMenu(String userEmail) {
        int choice = -1;
        while (choice != 6) {
            mainView.displayAfterLogin(scanner);
            choice = mainView.getUserChoice();
            switch (choice) {
                case 1:
                    getListAllBloggersPresenter().begin();
                    break;
                case 2:
                    getAddBlogPresenter().begin(userEmail);
                    break;
                case 3:
                    getListAllBlogsPresenter().begin();
                    break;
                case 4:
                    getAddReadersPresenter().begin(userEmail);
                    break;
                case 5:
                    getReadBlogsPresenter().begin(userEmail);
                    break;
                case 6:
                    System.exit(0);
                default:
                    InvalidSelectionView invalidSelectionView = new InvalidSelectionView();
                    invalidSelectionView.display("Select a number from 1-6.");
            }
        }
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

    private ReadBlogsPresenter getReadBlogsPresenter() {
        if (readBlogsPresenter == null) {
            readBlogsPresenter = new ReadBlogsPresenter(service, scanner);
        }
        return readBlogsPresenter;
    }

    private LoginBloggerPresenter getLoginBloggerPresenter() {
        if (loginBloggerPresenter == null) {
            loginBloggerPresenter = new LoginBloggerPresenter(service, scanner, encoder);
        }
        return loginBloggerPresenter;
    }

    private RegisterBloggerPresenter getRegisterBloggerPresenter() {
        if (registerBloggerPresenter == null) {
            registerBloggerPresenter = new RegisterBloggerPresenter(service, scanner);
        }
        return registerBloggerPresenter;
    }

    private ListAllBloggersPresenter getListAllBloggersPresenter() {
        if (listAllBloggersPresenter == null) {
            listAllBloggersPresenter = new ListAllBloggersPresenter(service);
        }
        return listAllBloggersPresenter;
    }

    private AddReadersPresenter getAddReadersPresenter() {
        if (addReadersPresenter == null) {
            addReadersPresenter = new AddReadersPresenter(service, scanner);
        }
        return addReadersPresenter;
    }

}
