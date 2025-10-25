package com.example.library.view;

import com.example.library.controller.Controller;

import java.util.Scanner;

public class ConsoleMenu {
    private Scanner scanner;
    private Controller controller;

    public ConsoleMenu(Controller controller, Scanner scanner) {
        this.controller = controller;
        this.scanner = scanner;
    }

    public void start() {
        System.out.println("Менеджер библиотеки готов к работе!");

        boolean running = true;
        while (running) {
            int choice = mainMenu();
            switch (choice) {
                case 0:
                    running = false;
                    System.out.println("Выполнение программы завершено");
                    continue;
                case 1:
                    System.out.println("Введите на разных строчках:\nНазвание книги\nАвтор Книги\nЖанр\n" +
                            "Название издательства\nГод издания");
                    String title = scanner.nextLine();
                    String author = scanner.nextLine();
                    String genre = scanner.nextLine();
                    String publication = scanner.nextLine();
                    int publicationYear = Integer.parseInt(scanner.nextLine());
                    this.addNewBookByInput(title, author, genre, publication, publicationYear);
                    continue;
                case 2:
                    System.out.println("Введите путь до файла");
                    String fileName = scanner.nextLine();
                    this.addNewBookByFile(fileName);
                    continue;
                case 3:
                    System.out.println("Введите на разных строчках:\nНазвание книги, которое хотите поменять\nАтрибут, который хотите поменять\nНовое значение выбранного атрибута");
                    String bookTitle = scanner.nextLine();
                    String attribute = scanner.nextLine();
                    String value = scanner.nextLine();
                    this.changeBookInfo(bookTitle, attribute, value);
                    continue;
                case 4:
                    this.printBookList();
                    continue;
                case 5:
                    System.out.println("Введите путь до файла");
                    fileName = scanner.nextLine();
                    this.saveBookListToFile(fileName);
                    continue;
                case 6:
                    System.out.println("Введите название книги");
                    title = scanner.nextLine();
                    this.findBookByTitle(title);
                    continue;
                case 7:
                    System.out.println("Введите на разных строчках:\nВведите атрибут для поиска\nВведите значение атрибута");
                    attribute = scanner.nextLine();
                    int newValue = Integer.parseInt(scanner.nextLine());
                    this.findBookByAttributes(attribute, String.valueOf(newValue));
                    continue;
            }
        }
    }

    private int mainMenu() {
        System.out.println("Главное меню менеджера библиотеки\nДля выбора действия выберите один из следующих вариантов:");
        System.out.println("1 - Добавить новую книгу в библиотеку из консоли");
        System.out.println("2 - Добавить новую книгу в библиотеку из файла");
        System.out.println("3 - Поменять информацию о существующей книге");
        System.out.println("4 - Вывести список книг в консоль");
        System.out.println("5 - Вывести и сохранить список книг в файл");
        System.out.println("6 - Найти книгу по названию");
        System.out.println("7 - Найти книгу по аттрибутам");
        System.out.println("0 - Завершить программу");

        return Integer.parseInt(scanner.nextLine());
    }

    public void findBookByTitle(String title) { // 6
        this.controller.handleFindBookByTitle(title);
    }

    public void addNewBookByInput(String title, String author, String genre, String publication, int publicationYear) { // 1
        this.controller.handleAddNewBookByInput(title, author, genre, publication, publicationYear);
    }

    public void addNewBookByFile(String fileName) { // 2
        this.controller.handleAddNewBookByFile(fileName);
    }

    public void changeBookInfo(String bookTitle, String attribute, String value) { // 3
        this.controller.handleChangeBookInfo(bookTitle, attribute, value);
    }

    public void printBookList() { // 4
        for (int i = 0; i < this.controller.handlePrintBookList().size(); i++) {
            System.out.println(this.controller.handlePrintBookList().get(i));
            System.out.println("\n");
        }
    }

    public void saveBookListToFile(String fileName) { // 5
        this.controller.handleSaveBookListToFile(fileName);
    }

    public void findBookByAttributes(String attribute, String value) { // 7
        this.controller.handleFindBookByAttributes(attribute, value);
    }


}
