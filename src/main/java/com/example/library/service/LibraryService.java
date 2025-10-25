package com.example.library.service;

import java.util.ArrayList;
import java.util.List;

import com.example.library.model.Book;
import com.example.library.model.Library;

public class LibraryService {
    private Library library;

    public LibraryService(Library library) {
        this.library = library;
    }

    //getter
    public Library getLibrary() {
        return this.library;
    }

    private Book findBook(String bookTitle) {
        for (int i = 0; i < this.library.getBooks().size(); i++) {
            if (this.library.getBooks().get(i).getTitle() == bookTitle) {
                return this.library.getBooks().get(i);
            }
        }
        return null;
    }

    public void changeBookInfo(String bookTitle, String attribute, String value) {
        Book book = this.findBook(bookTitle);
        attribute.toLowerCase();
        if (book == null) {
            return;
        }
        if (attribute == "title") {
            book.setTitle(value);
        }
        else if (attribute == "author") {
            book.setAuthor(value);
        }
        if (attribute == "genre") {
            book.setGenre(value);
        }
        if (attribute == "publication") {
            book.setPublication(value);
        }
        if (attribute == "publicationYear") {
            book.setPublicationYear(Integer.parseInt(value));
        }
    }

    public List<String> findBookByTitle(String bookTitle) {
        List<String> res = new ArrayList<String>(); // на случай, если будет несколько книг с одним и тем же названием
        for (int i = 0; i < this.library.getBooks().size(); i++) {
            if (this.library.getBooks().get(i).getTitle() == bookTitle) {
                res.add(this.library.getBooks().get(i).getBookInfo());
            }
        }
        return res;
    }

    public List<String> findBookByAuthor(String author) {
        List<String> res = new ArrayList<String>(); // на случай, если будет несколько книг с одним и тем же названием
        for (int i = 0; i < this.library.getBooks().size(); i++) {
            if (this.library.getBooks().get(i).getAuthor() == author) {
                res.add(this.library.getBooks().get(i).getBookInfo());
            }
        }
        return res;
    }

    public List<String> findBookByGenre(String genre) {
        List<String> res = new ArrayList<String>(); // на случай, если будет несколько книг с одним и тем же названием
        for (int i = 0; i < this.library.getBooks().size(); i++) {
            if (this.library.getBooks().get(i).getGenre() == genre) {
                res.add(this.library.getBooks().get(i).getBookInfo());
            }
        }
        return res;
    }

    public List<String> findBookByPublication(String publication) {
        List<String> res = new ArrayList<String>(); // на случай, если будет несколько книг с одним и тем же названием
        for (int i = 0; i < this.library.getBooks().size(); i++) {
            if (this.library.getBooks().get(i).getPublication() == publication) {
                res.add(this.library.getBooks().get(i).getBookInfo());
            }
        }
        return res;
    }

    public List<String> findBookByPublicationYear(int publicationYear) {
        List<String> res = new ArrayList<String>(); // на случай, если будет несколько книг с одним и тем же названием
        for (int i = 0; i < this.library.getBooks().size(); i++) {
            if (this.library.getBooks().get(i).getPublicationYear() == publicationYear) {
                res.add(this.library.getBooks().get(i).getBookInfo());
            }
        }
        return res;
    }

    public List<String> findBookByAvailable(boolean available) {
        List<String> res = new ArrayList<String>(); // на случай, если будет несколько книг с одним и тем же названием
        for (int i = 0; i < this.library.getBooks().size(); i++) {
            if (this.library.getBooks().get(i).getAvailable() == available) {
                res.add(this.library.getBooks().get(i).getBookInfo());
            }
        }
        return res;
    }

    public List<String> getListOfBooks() {
        List<String> res = new ArrayList<String>();
        for (int i = 0; i < this.library.getBooks().size(); i++) {
            res.add(this.library.getBooks().get(i).getBookInfo());
        }
        return res;
    }

    public void addNewBook(String title, String author, String genre, String publication, int publicationYear) {
        Book newBook = new Book(title, author, genre, publication, publicationYear);
        this.library.addBook(newBook);
    }
}
