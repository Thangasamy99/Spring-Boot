package com.hotelmanagementapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hotelmanagementapp.dto.BookDto;
import com.hotelmanagementapp.entity.Book;
import com.hotelmanagementapp.rep.BookRep;

@Service
public class BookService {

	@Autowired
	private BookRep bookRep;
	
	public List<Book> getAllBooks() {
		// TODO Auto-generated method stub
		return bookRep.findAll();
	}

	public Book getBookById(long id) {
		// TODO Auto-generated method stub
		Book book=bookRep.findById(id).orElseThrow(()-> new RuntimeException("Book Not Found"));
		
		return book;
	}

	public Book addBook(BookDto bookDto) {
		// TODO Auto-generated method stub
		Book book=new Book();
		book.setAuthor(bookDto.getAuthor());
		book.setAvailable(bookDto.isAvailable());
		book.setIsbn(bookDto.getIsbn());
		book.setQuantity(bookDto.getQuantity());
		book.setTitle(bookDto.getTitle());
		return bookRep.save(book);
	}

	public Book updateBook(long id, BookDto bookDto) {
		// TODO Auto-generated method stub
		Book oldBook=bookRep.findById(id).orElseThrow(()-> new RuntimeException("Book Not Found"));
		
		oldBook.setAuthor(bookDto.getAuthor());
		oldBook.setAvailable(bookDto.isAvailable());
		oldBook.setIsbn(bookDto.getIsbn());
		oldBook.setQuantity(bookDto.getQuantity());
		oldBook.setTitle(bookDto.getTitle());
		return bookRep.save(oldBook);
	}

	public void deleteBookById(long id) {
		// TODO Auto-generated method stub
		bookRep.deleteById(id);
		
	}
	

}
