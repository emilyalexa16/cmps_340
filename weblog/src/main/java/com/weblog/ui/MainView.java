package com.weblog.ui;

import java.util.Scanner;

import com.weblog.ui.views.LoginBloggerView;
import com.weblog.ui.views.OptionsAfterLoginView;

public class MainView {
    private int choice = -1;

    public void displayBeforeLogin(Scanner scanner) {
        LoginBloggerView loginBloggerView = new LoginBloggerView();
        loginBloggerView.mainMenu();
        choice = scanner.nextInt();
        scanner.nextLine();
    }

    public void displayAfterLogin(Scanner scanner) {
        OptionsAfterLoginView optionsAfterLoginView = new OptionsAfterLoginView();
        optionsAfterLoginView.display();
        choice = scanner.nextInt();
        scanner.nextLine();
    }

    public int getUserChoice() { return choice; }
}
