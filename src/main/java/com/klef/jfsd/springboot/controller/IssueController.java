package com.klef.jfsd.springboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.jfsd.springboot.entity.IssueRecord;
import com.klef.jfsd.springboot.service.IssueService;

@RestController
@RequestMapping("issue")
public class IssueController {

	@Autowired
	private IssueService issueService;
	
	@PostMapping("issuebook/{bookId}")
	public ResponseEntity<IssueRecord>issueBook(@PathVariable Long bookId){
		return ResponseEntity.ok(issueService.issueBook(bookId));
	}
	@PostMapping("returnbook/{issueRecordId}")
	public ResponseEntity<IssueRecord>returnBook(@PathVariable Long issueRecordId){
		return ResponseEntity.ok(issueService.returnBook(issueRecordId));
	}
}
