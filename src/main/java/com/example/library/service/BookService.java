package com.example.library.service;

import com.example.library.model.Book;

public class BookService {
    private Book book;

    public BookService(Book book) {
        this.book = book;
    }

    //getter
    public Book getBook() {
        return this.book;
    }

    public void changeBookInfo(String attribute, String value) {
        if (attribute == "title") {
            this.book.setTitle(value);
        }
        else if (attribute == "author") {
            this.book.setAuthor(value);
        }
        if (attribute == "genre") {
            this.book.setGenre(value);
        }
        if (attribute == "publication") {
            this.book.setPublication(value);
        }
        if (attribute == "publicationYear") {
            this.book.setPublicationYear(Integer.parseInt(value));
        }
    }
}
