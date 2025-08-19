package com.Book.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "books")
@Data
@NoArgsConstructor
@AllArgsConstructor
@NamedQuery(name ="Book.findAll",query = "select b from Book b")
public class Book {

	@Id
	@Column(name = "book_id")
	private Long id;

	@Column(name = "book_title")
	private String title;

	private String author;

}
