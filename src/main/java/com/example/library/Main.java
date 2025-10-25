package com.example.library;

import com.example.library.controller.Controller;
import com.example.library.model.Library;
import com.example.library.service.BookService;
import com.example.library.service.FileService;
import com.example.library.service.LibraryService;
import com.example.library.view.ConsoleMenu;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            Library library = new Library("Library");

            LibraryService libraryService = new LibraryService(library);
            FileService fileService = new FileService(libraryService);

            Controller controller = new Controller(libraryService, fileService);

            ConsoleMenu consoleMenu = new ConsoleMenu(controller, new Scanner(System.in));

            consoleMenu.start();

        } catch (Exception e) {
            System.err.println("Ошибка при запуске проекта: " + e.getMessage());
        }
    }
}
