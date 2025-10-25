package com.example.library.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Library {
    private String name;
    private List<Book> books;

    public Library(String name) {
        this.name = name;
        this.books = new ArrayList<Book>();
    }

    // getters
    public String getName() {
        return this.name;
    }

    public List<Book> getBooks() {
        return this.books;
    }

    // setters
    public void setName(String name) {
        this.name = name;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public void addBook(Book newBook) {
        this.books.add(newBook);
    }

    public void findBookByTitle(String bookTitle) {
        for (int i = 0; i < this.books.size(); i++) {
            if (Objects.equals(this.books.get(i).getTitle(), bookTitle)) {
                System.out.println("Book " + bookTitle + " is found!");

            }
        }
    }
}