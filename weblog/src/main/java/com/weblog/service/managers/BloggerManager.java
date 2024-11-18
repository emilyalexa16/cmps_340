package com.weblog.service.managers;

import java.util.List;
import com.weblog.entity.Blogger;

public interface BloggerManager {
    public Blogger createBlogger(Blogger blogger);
    public List<Blogger> getAllBloggers();
}
