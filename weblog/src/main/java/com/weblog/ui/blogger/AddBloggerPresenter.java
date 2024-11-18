package com.weblog.ui.blogger;

import java.util.Scanner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.weblog.service.Service;
import com.weblog.entity.Blogger;

public class AddBloggerPresenter {

    private Service service;

    public AddBloggerPresenter(Service service) {
        this.service = service;
    }

    public void begin() {
        Blogger blogger = new Blogger();
        Scanner scanner = new Scanner(System.in);
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(14);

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
        System.out.println("Blogger created!");
    }
}
