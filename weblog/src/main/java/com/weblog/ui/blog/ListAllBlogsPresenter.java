package com.weblog.ui.blog;

import java.util.List;
import java.util.ArrayList;
import com.weblog.service.Service;
import com.weblog.entity.Blog;

public class ListAllBlogsPresenter {

    private Service service;

    public ListAllBlogsPresenter(Service service) {
        this.service = service;
    }

    public void begin() {
        List<Blog> blogs = new ArrayList<Blog>();
        blogs = service.getAllBlogs();
        for (Blog blog : blogs) {
            System.out.println(blog.getId());
            System.out.println(blog.getTitle());
            System.out.println(blog.getBody());
            System.out.println(blog.getPrivacy());
            System.out.println(blog.getDateTime());
            System.out.println(blog.getBloggerName());
        }
    }
}
