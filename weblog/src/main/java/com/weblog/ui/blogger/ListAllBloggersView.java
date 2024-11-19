package com.weblog.ui.blogger;

import java.util.List;
import com.weblog.entity.Blogger;

public class ListAllBloggersView {

    private List<Blogger> bloggers;

    public ListAllBloggersView(List<Blogger> bloggers) {
        this.bloggers = bloggers;
    }

    public void display() {
        System.out.println();
        for (Blogger blogger : bloggers) {
            System.out.println("Email: " + blogger.getEmail());
            System.out.println("Name: " + blogger.getName());
            System.out.println("Address: " + blogger.getAddress());
            System.out.println();
        }
    }
}
