package com.weblog.db.DAO;

import com.weblog.entity.Blogger;
import com.weblog.entity.Reader;

public interface ReaderDAO {
    public Reader insert(Reader reader);
    public boolean isValidPair(Blogger blogger, Blogger follower);
}
