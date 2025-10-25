package com.example.library.controller;

import com.example.library.service.LibraryService;
import com.example.library.service.FileService;

import java.util.List;

public class Controller {
    private LibraryService libraryService;
    private FileService fileService;

    public Controller(LibraryService libraryService, FileService fileService) {
        this.libraryService = libraryService;
        this.fileService = fileService;
    }

    //getters
    public LibraryService getLibraryService() {
        return this.libraryService;
    }

    public void handleFindBookByTitle(String title) {
        for (int i = 0; i < this.libraryService.findBookByTitle(title).size(); i++) {
            System.out.println(this.libraryService.findBookByTitle(title).get(i));
        }
    }

    public void handleAddNewBookByInput(String title, String author, String genre, String publication, int publicationYear) {
        this.libraryService.addNewBook(title, author, genre, publication, publicationYear);
    }

    public List<String> handlePrintBookList() {
        return this.libraryService.getListOfBooks();
    }

    public void handleAddNewBookByFile(String filename) {
        this.fileService.addNewBookByFile(filename);
    }

    public void handleSaveBookListToFile(String fileName) {
        this.fileService.saveBookListToFile(fileName);
    }

    public void handleChangeBookInfo(String bookTitle, String attribute, String value) {
        this.libraryService.changeBookInfo(bookTitle, attribute, value);
    }

    public void handleFindBookByAttributes(String attribute, String value) {
        if (attribute == "title") {
            this.libraryService.findBookByTitle(value);
        }
        else if (attribute == "author") {
            this.libraryService.findBookByAuthor(value);
        }
        else if (attribute == "genre") {
            this.libraryService.findBookByGenre(value);
        }
        else if (attribute == "publication") {
            this.libraryService.findBookByPublication(value);
        }
        else if (attribute == "publicationYear") {
            this.libraryService.findBookByPublicationYear(Integer.parseInt(value));
        }
        else if (attribute == "available") {
            if (attribute == "available") {
                this.libraryService.findBookByAvailable(true);
            }
            if (attribute == "not available") {
                this.libraryService.findBookByAvailable(false);
            }
        }
    }
}


