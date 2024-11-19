package com.weblog.ui.blogger;

import java.util.Scanner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.weblog.service.Service;
import com.weblog.entity.Blogger;
import com.weblog.entity.BloggerInterest;

public class AddBloggerPresenter {

    private Service service;
    private Scanner scanner;
    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(14);

    public AddBloggerPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    public void begin() {
        Blogger blogger = createBloggerTuple();
        createInterestTuples(blogger);
        System.out.println("Blogger created!");
    }

    public Blogger createBloggerTuple() {
        Blogger blogger = new Blogger();

        System.out.print("Enter your email: ");
        blogger.setEmail(scanner.next());

        System.out.print("Create a password: ");
        String encodedPswd = encoder.encode(scanner.next());
        blogger.setPassword(encodedPswd);

        System.out.print("Create your blogger name: ");
        blogger.setName(scanner.next());

        System.out.print("Create your blogger address: ");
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
