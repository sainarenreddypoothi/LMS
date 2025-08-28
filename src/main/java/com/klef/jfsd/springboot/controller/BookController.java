package com.klef.jfsd.springboot.controller;

import java.util.List;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.jfsd.springboot.DTO.BookDTO;
import com.klef.jfsd.springboot.entity.Book;
import com.klef.jfsd.springboot.service.BookService;

@RestController
@RequestMapping("books")
public class BookController {

	@Autowired
	private BookService bookService;
	@GetMapping("getallbooks")
	public ResponseEntity<List<Book>> getAllBooks(){
		return ResponseEntity.ok(bookService.getAllBooks());
	}
	@GetMapping("getbyid/{id}")
	public ResponseEntity<Book>getBooksById(@PathVariable Long id){
		return ResponseEntity.ok(bookService.getbooksbyid(id));
	}
	
	@PostMapping("addbook")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Book>addBook(@RequestBody BookDTO bookDTO){
		return ResponseEntity.ok(bookService.addBook(bookDTO));
		
	}
	@PutMapping("updatebook/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> updateBook(@RequestBody BookDTO bookDTO , @PathVariable Long id){
		return ResponseEntity.ok(bookService.updateBook(bookDTO , id));
		
	}
	@DeleteMapping("deletebook/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void>deleteBook(@PathVariable Long id){
		bookService.deleteBook(id);
		return ResponseEntity.ok().build();
	}
}
