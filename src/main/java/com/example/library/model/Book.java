package com.example.library.model;

import java.util.Objects;

public class Book {
    private String title;
    private String author;
    private String genre;
    private String publication;
    private int publicationYear;
    private boolean available; // имеется ли книга в наличии в библиотеке

    public Book(String title, String author, String genre, String publication, int publicationYear) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.publication = publication;
        this.publicationYear = publicationYear;
        this.available = true; // доступна ли книга в библиотеке в данный момент
    }

    // getters
    public String getTitle() {
        return this.title;
    }

    public String getAuthor() {
        return this.author;
    }

    public String getGenre() {
        return this.genre;
    }

    public String getPublication() {
        return this.publication;
    }

    public int getPublicationYear() {
        return this.publicationYear;
    }

    public boolean getAvailable() {
        return this.available;
    }

    // setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setPublication(String publication) {
        this.publication = publication;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getBookInfo() {
        return String.format("Book info:\nTitle: %s\nAuthor: %s\nGenre: %s\nPublication: %s\nPublication year: %d",
                this.title, this.author, this.genre, this.publication, this.publicationYear);
    }

    public boolean isValid() {
        if (Objects.equals(this.title, "")) {
            return false;
        }
        if (Objects.equals(this.author, "")) {
            return false;
        }
        if (Objects.equals(this.genre, "")) {
            return false;
        }
        if (Objects.equals(this.publication, "")) {
            return false;
        }
        if (this.publicationYear == 0) {
            return false;
        }
        return true;
    }
}
