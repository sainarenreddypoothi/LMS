package com.klef.jfsd.springboot.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.klef.jfsd.springboot.entity.Book;
import com.klef.jfsd.springboot.entity.IssueRecord;
import com.klef.jfsd.springboot.entity.User;
import com.klef.jfsd.springboot.repository.BookRepository;
import com.klef.jfsd.springboot.repository.IssueRepository;
import com.klef.jfsd.springboot.repository.UserRepository;

@Service
public class IssueService {
	@Autowired
	private IssueRepository issueRepository;
	
	@Autowired
	private BookRepository bookRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	public IssueRecord issueBook(Long bookId) {
		Book book = bookRepository.findById(bookId).orElseThrow(()->new RuntimeException("book not found"));
		if(book.getQuantity()<=0 || !book.getIsAvailable()) {
			throw new RuntimeException("Book Not Found");
			
		}
		String username = SecurityContextHolder.getContext().getAuthentication().getName();
		User user = userRepository.findByUsername(username).orElseThrow(()-> new RuntimeException("User Not Found"));
		IssueRecord issueRecord = new IssueRecord();
		issueRecord.setBook(book);
		issueRecord.setIsReturned(false);
		issueRecord.setReturnDate(LocalDate.now().plusDays(14));
		issueRecord.setUser(user);
		issueRecord.setIssueDate(LocalDate.now());
		book.setQuantity(book.getQuantity()-1);
		if(book.getQuantity() == 0) {
			book.setIsAvailable(false);
		}
		bookRepository.save(book);
		return issueRepository.save(issueRecord);
		
	}
	public IssueRecord returnBook(Long issueRecordId) {
		IssueRecord issueRecord = issueRepository.findById(issueRecordId).orElseThrow(() -> new RuntimeException("Issue is not exist"));
		
		if(issueRecord.getIsReturned()){
			throw new RuntimeException("Book is Returned");
			
		}
		Book book = issueRecord.getBook();
		book.setIsAvailable(true);
		book.setQuantity(book.getQuantity()+1);
		issueRecord.setIsReturned(true);
		issueRecord.setReturnDate(LocalDate.now());
		bookRepository.save(book);
		return issueRepository.save(issueRecord);
	}
	

}
