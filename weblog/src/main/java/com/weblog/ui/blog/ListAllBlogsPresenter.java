package com.weblog.ui.blog;

import java.util.List;
import java.util.ArrayList;
import com.weblog.service.Service;
import com.weblog.ui.views.ListAllBlogsView;
import com.weblog.entity.Blog;

public class ListAllBlogsPresenter {

    private Service service;

    public ListAllBlogsPresenter(Service service) {
        this.service = service;
    }

    public void begin() {
        List<Blog> blogs = new ArrayList<Blog>();
        blogs = service.getAllBlogs();
        ListAllBlogsView view = new ListAllBlogsView(blogs);
        view.display();
    }
}
