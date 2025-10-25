package com.example.library.service;

import com.example.library.model.Book;

import java.util.Objects;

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
        if (Objects.equals(attribute, "title")) {
            this.book.setTitle(value);
        }
        else if (Objects.equals(attribute, "author")) {
            this.book.setAuthor(value);
        }
        if (Objects.equals(attribute, "genre")) {
            this.book.setGenre(value);
        }
        if (Objects.equals(attribute, "publication")) {
            this.book.setPublication(value);
        }
        if (Objects.equals(attribute, "publicationYear")) {
            this.book.setPublicationYear(Integer.parseInt(value));
        }
    }
}
