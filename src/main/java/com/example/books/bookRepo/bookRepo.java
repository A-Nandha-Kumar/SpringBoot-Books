package com.example.books.bookRepo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.books.bookModel.bookModel;

public interface bookRepo extends JpaRepository<bookModel, Integer>{}
