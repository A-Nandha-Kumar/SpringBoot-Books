package com.example.books.bookModel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="book_details")
public class bookModel {
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE)
	@Column(name="S.no")
    private int id;
	
	@Column(name="Title")
    private String title;
	
	@Column(name="Author")
    private String author;
	
	public bookModel(){}

    public bookModel(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public int getId() {
        return id;
    }   
    public void setId(int id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
}
