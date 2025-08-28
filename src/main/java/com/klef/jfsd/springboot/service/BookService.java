package com.klef.jfsd.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.jfsd.springboot.DTO.BookDTO;
import com.klef.jfsd.springboot.entity.Book;
import com.klef.jfsd.springboot.repository.BookRepository;

@Service
public class BookService {

	@Autowired
	private BookRepository bookRepository;
	
	public List<Book> getAllBooks(){
		return bookRepository.findAll();
	}
	
	public Book getbooksbyid(Long id) {
		Book book = bookRepository.findById(id).orElseThrow(()->new RuntimeException("Book Not Found"));
		return book;
	}
	
	public Book addBook(BookDTO bookDTO) {
		Book book1 = new Book();
		book1.setAuthor(bookDTO.getAuthor());
		book1.setIsAvailable(bookDTO.getIsAvailable());
		book1.setIsbn(bookDTO.getIsbn());
		book1.setQuantity(bookDTO.getQuantity());
		book1.setTitle(bookDTO.getTitle());
		return  bookRepository.save(book1);
	}
	public String updateBook(BookDTO bookDTO , Long id) {
		Optional<Book> book = bookRepository.findById(id);
		Book book1 =book.get();
		if(book!= null)
		{
			book1.setAuthor(bookDTO.getAuthor());
			book1.setIsAvailable(bookDTO.getIsAvailable());
			book1.setIsbn(bookDTO.getIsbn());
			book1.setQuantity(bookDTO.getQuantity());
			book1.setTitle(bookDTO.getTitle());
			return "Updated Sucessfull";
		}
		return "Not Found";
	}
	public void deleteBook(Long id) {
		Optional<Book>book = bookRepository.findById(id);
		Book book1 = new Book();
		bookRepository.delete(book.get());
	}
}
