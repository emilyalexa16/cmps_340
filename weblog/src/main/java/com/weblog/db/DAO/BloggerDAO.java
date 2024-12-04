package com.weblog.db.DAO;

import java.util.ArrayList;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.weblog.entity.Blogger;

public interface BloggerDAO {
    public Blogger insert(Blogger blogger);
    public Blogger getBlogger(String email);
    public ArrayList<Blogger> getAllBloggers();
    public boolean isValid(String email, String plainTextPassword, BCryptPasswordEncoder encoder);
}
