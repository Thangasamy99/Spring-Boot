package com.hotelmanagementapp.service;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.hotelmanagementapp.entity.Book;
import com.hotelmanagementapp.entity.IssueRecord;
import com.hotelmanagementapp.entity.User;
import com.hotelmanagementapp.rep.BookRep;
import com.hotelmanagementapp.rep.IssueRecordRep;
import com.hotelmanagementapp.rep.UserRep;

@Service
public class IssueRecordService {

	@Autowired
	private IssueRecordRep issueRecordRep;
	
	@Autowired
	private BookRep bookRep;
	
	@Autowired
	private UserRep userRep;
	
	public IssueRecord issueTheBook(long id) {
		// TODO Auto-generated method stub
		Book book=bookRep.findById(id).orElseThrow(()-> new RuntimeException("Book Not Found"));
		
		if(book.getQuantity()<=0 || !book.isAvailable()) {
			throw new RuntimeException("Book is not available");
		}
		
		String userName= SecurityContextHolder.getContext().getAuthentication().getName();
		User user=userRep.findByUsername(userName).orElseThrow(()-> new RuntimeException("User not found"));
		
		IssueRecord issueRecord=new IssueRecord();
		issueRecord.setIssueDdate(LocalDate.now());
		issueRecord.setDueDate(LocalDate.now().plusDays(14));
		issueRecord.setReturned(false);
		issueRecord.setUser(user);
		issueRecord.setBook(book);
		
		book.setQuantity(book.getQuantity()-1);
		if(book.getQuantity()==0) {
			book.setAvailable(false);
		}
		bookRep.save(book);
		
		return issueRecordRep.save(issueRecord);
	}

	public IssueRecord returnTheBook(long id) {
		// TODO Auto-generated method stub
		IssueRecord issueRecord= issueRecordRep.findById(id).orElseThrow(()-> new RuntimeException("Issue Record not found"));
		
		if(issueRecord.isReturned()) {
			throw new RuntimeException("Book is already returned ");
		}
		Book book= issueRecord.getBook();
		book.setQuantity(book.getQuantity()+1);
		book.setAvailable(true);
		bookRep.save(book);
		
		
		issueRecord.setReturnDate(LocalDate.now());
		issueRecord.setReturned(true);
		return issueRecordRep.save(issueRecord);
	}

}
