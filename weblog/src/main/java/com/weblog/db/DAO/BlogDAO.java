package com.weblog.db.DAO;

import java.util.ArrayList;
import com.weblog.entity.Blog;

public interface BlogDAO {
    public Blog insert(Blog blog);
    public ArrayList<Blog> getAllBlogs();
}

