package com.hotelmanagementapp.rep;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotelmanagementapp.entity.Book;

public interface BookRep extends JpaRepository<Book, Long>  {

}
