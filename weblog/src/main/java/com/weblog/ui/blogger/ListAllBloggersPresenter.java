package com.weblog.ui.blogger;

import java.util.List;
import java.util.ArrayList;
import com.weblog.service.Service;
import com.weblog.entity.Blog;
import com.weblog.entity.Blogger;

public class ListAllBloggersPresenter {

    private Service service;

    public ListAllBloggersPresenter(Service service) {
        this.service = service;
    }

    public void begin() {
        List<Blogger> bloggers = new ArrayList<Blogger>();
        bloggers = service.getAllBloggers();
        for (Blogger blogger : bloggers) {
            System.out.println(blogger.getEmail());
            System.out.println(blogger.getName());
            System.out.println(blogger.getAddress());
        }
    }
}