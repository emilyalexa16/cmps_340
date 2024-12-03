package com.weblog.ui.blogger;

import java.util.Scanner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.weblog.service.Service;
import com.weblog.ui.views.RegisterBloggerView;
import com.weblog.entity.Blogger;
import com.weblog.entity.BloggerInterest;

public class RegisterBloggerPresenter {

    private Service service;
    private Scanner scanner;
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(14);
    RegisterBloggerView registerBloggerView = new RegisterBloggerView();
    private String userEmail;

    public RegisterBloggerPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    public String begin() {
        Blogger blogger = createBloggerTuple();
        createInterestTuples(blogger);
        registerBloggerView.confirmationMessage();
        userEmail = blogger.getEmail();
        return userEmail;
    }

    public Blogger createBloggerTuple() {
        Blogger blogger = new Blogger();
        
        registerBloggerView.enterEmail();
        blogger.setEmail(scanner.next());

        registerBloggerView.createPassword();
        String encodedPswd = encoder.encode(scanner.next());
        blogger.setPassword(encodedPswd);

        registerBloggerView.createName();
        blogger.setName(scanner.next());

        registerBloggerView.enterAddress();
        blogger.setAddress(scanner.next());

        blogger = service.createBlogger(blogger);
        return blogger;
    }

    public void createInterestTuples(Blogger blogger) {
        System.out.print("Enter any number of interests, separated by commas: ");
        scanner.nextLine(); // consume leftover new line
        String input = scanner.nextLine();
        String cleanedInput = input.replaceAll(" ", "");
        String[] interests = cleanedInput.split(",");
        for (String interest : interests) {
            BloggerInterest tuple = new BloggerInterest();
            tuple.setEmail(blogger.getEmail());
            tuple.setInterest(interest);
            tuple = service.createBloggerInterest(tuple);
        }
    }
}
