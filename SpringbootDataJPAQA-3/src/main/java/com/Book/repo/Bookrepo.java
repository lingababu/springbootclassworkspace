package com.Book.repo;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.Book.entity.Book;

@Repository
public interface Bookrepo extends CrudRepository<Book, Long> {
	
	List<Book> findAll();

}
