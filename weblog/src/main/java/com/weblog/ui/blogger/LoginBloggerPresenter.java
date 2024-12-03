package com.weblog.ui.blogger;

import java.util.Scanner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.weblog.ui.views.LoginBloggerView;
import com.weblog.service.Service;

public class LoginBloggerPresenter {

    private Service service;
    private Scanner scanner;
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(14);

    private String validEmail;
    private boolean loginSuccessful;

    public LoginBloggerPresenter(Service service, Scanner scanner, BCryptPasswordEncoder encoder) {
        this.service = service;
        this.scanner = scanner;
        this.encoder = encoder;
    }

    public void begin() {
        LoginBloggerView loginBloggerView = new LoginBloggerView();

        loginBloggerView.enterEmail();
        String emailInput = scanner.next();

        loginBloggerView.enterPassword();
        String password = scanner.next();

        // authenticate email and password
        boolean isValid = service.bloggerIsValid(emailInput, password, encoder);
        if (isValid) {
            loginBloggerView.successMessage();
            loginSuccessful = true;
            validEmail = emailInput;
        } else {
            loginBloggerView.failureMessage();
            loginSuccessful = false;
        }
    }
    
    public String getEmail() { return validEmail; }

    public boolean loginSuccessful() { return loginSuccessful; }

}
