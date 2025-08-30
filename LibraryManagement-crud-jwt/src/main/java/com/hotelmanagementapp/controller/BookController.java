package com.hotelmanagementapp.controller;

import java.util.List;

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

import com.hotelmanagementapp.dto.BookDto;
import com.hotelmanagementapp.entity.Book;
import com.hotelmanagementapp.service.BookService;

@RestController
@RequestMapping("books")
public class BookController {

	@Autowired
	private BookService bookService;
	
	@GetMapping("/allboks")
	public ResponseEntity<List<Book>> getAllbooks(){
		return ResponseEntity.ok(bookService.getAllBooks());
		
	}
	
	@GetMapping("/allbooks/{id}")
	public ResponseEntity<Book> getBookByid(@PathVariable long id){
		return ResponseEntity.ok(bookService.getBookById(id));
	}
	
	@PostMapping("/addbook")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Book> addBook(@RequestBody BookDto bookDto){
		return ResponseEntity.ok(bookService.addBook(bookDto));
	}
	
	@PutMapping("/updatebook/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Book> updateBook(@PathVariable long id,@RequestBody BookDto bookDto){
		return ResponseEntity.ok(bookService.updateBook(id,bookDto));
	}
	
	@DeleteMapping("deletebook/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void> deleteBook(@PathVariable long id){
		bookService.deleteBookById(id);
		return ResponseEntity.ok().build();
	}
	
}
