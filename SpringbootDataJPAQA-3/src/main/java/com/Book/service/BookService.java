package com.Book.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Book.entity.Book;
import com.Book.repo.Bookrepo;

@Service
//@Slf4j
public class BookService {

	@Autowired
	Bookrepo bookrepo;

	private Logger logger = LoggerFactory.getLogger(BookService.class);

	public Book save(Book book) {
		logger.debug("Saved method started.");

		try {
			Book savedBook = bookrepo.save(book);

			logger.info("Book details are saved successfully.");

			return savedBook;
		} catch (Exception e) {
			logger.error("Exception occured while saving data " + e.getMessage());

			return null;

		} finally {
			logger.info("Save method execution completed");

		}

	}

	public List<Book> getAllBooks() {

		try {

			logger.debug("Retrive all method started");

			List<Book> booksList = bookrepo.findAll();

			logger.info("Logic executed sucessfully.");

			return booksList;

		} catch (Exception e) {

			logger.error("Exception occured: " + e.getMessage());

			return null;

		} finally {

			logger.info("Retrive method execution completed.");
		}
	}

}
