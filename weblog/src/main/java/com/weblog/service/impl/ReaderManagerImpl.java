package com.weblog.service.impl;

import com.weblog.db.Repository;
import com.weblog.entity.Blogger;
import com.weblog.entity.Reader;
import com.weblog.service.managers.ReaderManager;

public class ReaderManagerImpl implements ReaderManager {
    
    private Repository repository;

    public ReaderManagerImpl (Repository repository) {
        this.repository = repository;
    }

    @Override
    public Reader createReader(Reader reader) {
        return repository.insertReader(reader);
    }

    @Override
    public boolean isValidPair(Blogger blogger, Blogger follower) {
        return repository.isValidPair(blogger, follower);
    }
}
