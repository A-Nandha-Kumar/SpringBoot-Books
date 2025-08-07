package com.example.books.bookService;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.books.bookModel.bookModel;
import com.example.books.bookRepo.bookRepo;


@Service
public class bookService {
	
	@Autowired
	bookRepo repo;
	
    public ArrayList<bookModel> getAllBooks(){
        return (ArrayList<bookModel>) repo.findAll();
    }

  
    public Optional<bookModel> getBookById(int id){
        return repo.findById(id);
    }

    public bookModel addBook(bookModel bookDetails) {
    	return repo.save(bookDetails);
    }

    public bookModel updateBook(bookModel bookDetails, int id){
    	bookModel oldBook = repo.findById(id).orElseThrow(()->new RuntimeException("ID not found: "+id));
    	oldBook.setTitle(bookDetails.getTitle());
    	oldBook.setAuthor(bookDetails.getAuthor());
        return repo.save(oldBook);
    }


    public String deleteBook(int id){
    	Optional<bookModel> book = repo.findById(id);
        if(book==null){
            throw new RuntimeException("Book not found with id: " + id);
        }
        else{
            repo.deleteById(id);
            return "Book with id: " + id + " deleted successfully";
        }
    }
}
