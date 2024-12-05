package com.weblog.service.managers;

import com.weblog.entity.Blogger;
import com.weblog.entity.Reader;

public interface ReaderManager {
    public Reader createReader(Reader reader);
    public boolean isValidPair(Blogger blogger, Blogger follower);
}
