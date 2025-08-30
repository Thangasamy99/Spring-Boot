package com.hotelmanagementapp.dto;

import lombok.Data;

@Data
public class BookDto {

	
	private String title;
	private String author;
	private String isbn;
	private int quantity;
	private boolean isAvailable;
}
