package com.weblog.db.DAO;

import java.util.ArrayList;
import com.weblog.entity.Blogger;

public interface BloggerDAO {
    public Blogger insert(Blogger blogger);
    public ArrayList<Blogger> getAllBloggers();
}
