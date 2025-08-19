package com.Book.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.Book.entity.Book;
import com.Book.service.BookService;

@Component
public class BookRunner implements ApplicationRunner {

	@Autowired
	BookService bookService;

	@Override
	public void run(ApplicationArguments args) throws Exception {

		Book book1 = new Book(1L, "Java", "James Gosling");
		Book book2 = new Book(2L, "Python", "XYZ");
		Book book3 = new Book(3L, ".Net", "PQR");

		bookService.save(book1);
		bookService.save(book2);
		bookService.save(book3);
		
		
		List<Book> bookslst =bookService.getAllBooks();
		
		bookslst.forEach(System.out :: println);

	}

}
