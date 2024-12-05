package com.weblog;

import java.sql.*;

import com.weblog.db.DAO.BlogDAO;
import com.weblog.db.DAO.BloggerDAO;
import com.weblog.db.DAO.BloggerInterestDAO;
import com.weblog.db.DAO.ReaderDAO;

import com.weblog.db.impl.BlogDAOImpl;
import com.weblog.db.impl.BloggerDAOImpl;
import com.weblog.db.impl.BloggerInterestDAOImpl;
import com.weblog.db.impl.ReaderDAOImpl;

import com.weblog.db.Repository;

import com.weblog.service.managers.BlogManager;
import com.weblog.service.managers.BloggerManager;
import com.weblog.service.managers.ReaderManager;

import com.weblog.service.impl.BlogManagerImpl;
import com.weblog.service.impl.BloggerManagerImpl;
import com.weblog.service.impl.ReaderManagerImpl;

import com.weblog.service.Service;

import com.weblog.ui.MainPresenter;

public class WeBlog {

    public static final String URL = "jdbc:postgresql://localhost:5432/mydb";
    public static final String USER = "dbuser";
    public static final String PASSWORD = "my@PSWD123";
    
	public static void main(String[] args) {
		System.out.println("WeBlog starting...");

		WeBlog weBlog = new WeBlog();
		weBlog.begin();
	}

	public void begin() {
		try (Connection db = DriverManager.getConnection(URL, USER, PASSWORD);) {
			BlogDAO blogDAO = new BlogDAOImpl(db);
			BloggerDAO bloggerDAO = new BloggerDAOImpl(db);
			BloggerInterestDAO bloggerInterestDAO = new BloggerInterestDAOImpl(db);
			ReaderDAO readerDAO = new ReaderDAOImpl(db);
			Repository repository = new Repository(blogDAO, bloggerDAO, bloggerInterestDAO, readerDAO);

			BlogManager blogManager = new BlogManagerImpl(repository);
			BloggerManager bloggerManager = new BloggerManagerImpl(repository);
			ReaderManager readerManager = new ReaderManagerImpl(repository);
			Service service = new Service(blogManager, bloggerManager, readerManager);

			MainPresenter mainPresenter = new MainPresenter(service);
			mainPresenter.begin();
		} catch (Exception e) { e.printStackTrace(); }
	}

}
