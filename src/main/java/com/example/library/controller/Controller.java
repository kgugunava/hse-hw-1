package com.example.library.controller;

import com.example.library.service.LibraryService;
import com.example.library.service.FileService;

import java.util.List;
import java.util.Objects;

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
        if (Objects.equals(attribute, "title")) {
            for (int i = 0; i < this.libraryService.findBookByTitle(value).size(); i++) {
                System.out.println(this.libraryService.findBookByTitle(value).get(i));
            }
        }
        else if (Objects.equals(attribute, "author")) {
            for (int i = 0; i < this.libraryService.findBookByAuthor(value).size(); i++) {
                System.out.println(this.libraryService.findBookByAuthor(value).get(i));
            }
        }
        else if (Objects.equals(attribute, "genre")) {
            for (int i = 0; i < this.libraryService.findBookByGenre(value).size(); i++) {
                System.out.println(this.libraryService.findBookByGenre(value).get(i));
            }
        }
        else if (Objects.equals(attribute, "publication")) {
            for (int i = 0; i < this.libraryService.findBookByPublication(value).size(); i++) {
                System.out.println(this.libraryService.findBookByPublication(value).get(i));
            }
        }
        else if (Objects.equals(attribute, "publicationYear")) {
            for (int i = 0; i < this.libraryService.findBookByPublicationYear(Integer.parseInt(value)).size(); i++) {
                System.out.println(this.libraryService.findBookByPublicationYear(Integer.parseInt(value)).get(i));
            }
        }
        else if (Objects.equals(attribute, "available")) {
            if (Objects.equals(value, "available")) {
                boolean isAvailable = true;
                for (int i = 0; i < this.libraryService.findBookByAvailable(isAvailable).size(); i++) {
                    System.out.println(this.libraryService.findBookByAvailable(isAvailable).get(i));
                }
            }
            if (Objects.equals(value, "not available")) {
                boolean isAvailable = false;
                for (int i = 0; i < this.libraryService.findBookByAvailable(isAvailable).size(); i++) {
                    System.out.println(this.libraryService.findBookByAvailable(isAvailable).get(i));
                }
            }
        }
    }
}


