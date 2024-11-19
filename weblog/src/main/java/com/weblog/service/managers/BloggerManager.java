package com.weblog.service.managers;

import java.util.List;
import com.weblog.entity.Blogger;
import com.weblog.entity.BloggerInterest;

public interface BloggerManager {
    public Blogger createBlogger(Blogger blogger);
    public BloggerInterest createBloggerInterest(BloggerInterest interest);
    public List<Blogger> getAllBloggers();
}
