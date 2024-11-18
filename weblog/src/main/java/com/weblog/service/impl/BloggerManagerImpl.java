package com.weblog.service.impl;

import java.util.List;
import com.weblog.db.Repository;
import com.weblog.entity.Blogger;
import com.weblog.service.managers.BloggerManager;

public class BloggerManagerImpl implements BloggerManager {

    private Repository repository;

    public BloggerManagerImpl(Repository repository) {
        this.repository = repository;
    }

    @Override
    public Blogger createBlogger(Blogger blogger) {
        return repository.insertBlogger(blogger);
    }

    @Override
    public List<Blogger> getAllBloggers() {
        return repository.getAllBloggers();
    }

}
