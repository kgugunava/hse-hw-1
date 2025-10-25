package com.example.library.service;

import com.example.library.model.Book;
import com.example.library.service.LibraryService;

import java.io.*;
import java.util.*;

public class FileService {
    private LibraryService libraryService;

    public FileService(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    public void saveBookListToFile(String fileName) {
        List<String> bookList = this.libraryService.getListOfBooks();

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("Библиотека: " + libraryService.getLibrary().getName());
            writer.println("Сохранено: " + new java.util.Date());
            writer.println("Всего книг: " + bookList.size());
            writer.println();

            for (int i = 0; i < bookList.size(); i++) {
                String book = bookList.get(i);
                saveBookToWriter(writer, book, i + 1);
                writer.println();
            }

            System.out.println("Успешно сохранено " + bookList.size() + " книг в файл: " + fileName);
        }

        catch (IOException e) {
            System.err.println("Ошибка сохранения: " + e.getMessage());
        }
    }

    private void saveBookToWriter(PrintWriter writer, String book, int number) {
        writer.println("=== Книга #" + number + " ===");
        writer.println(book);
    }

    public void addNewBookByFile(String fileName) {
        try {
            File file = new File(fileName);

            if (!file.exists()) {
                System.err.println("Файла не существует");
            }
            if (!file.isFile()) {
                System.err.println("Передан не файл");
            }
            if (!file.canRead()) {
                System.err.println("Нет доступа для чтения файла");
            }

            Map<String, String> bookData = readBookDataFromFile(file);

            Book newBook = createBookFromData(bookData);

            if (!newBook.isValid()) {
                System.err.println("Данные невалидны");
            }

            this.libraryService.addNewBook(newBook.getTitle(), newBook.getAuthor(), newBook.getGenre(),
                    newBook.getPublication(), newBook.getPublicationYear());

        }
        catch (IOException e) {
            System.err.println("Ошибка чтения файла: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Ошибка обработки файла: " + e.getMessage());
        }
    }

    private Map<String, String> readBookDataFromFile(File file) throws IOException {
        Map<String, String> bookData = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber += 1;
                line = line.trim();

                String[] curLine = parseLine(line);
                if (curLine != null) {
                    String key = curLine[0].trim();
                    String value = curLine[1].trim();
                    bookData.put(key, value);
                }
            }
        }

        if (bookData.isEmpty()) {
            throw new IOException("Не удалось считать данные о книге");
        }

        return bookData;
    }

    private String[] parseLine(String line) {
        String[] separators = {":", "="};

        for (String sep : separators) {
            int sepIndex = line.indexOf(sep);
            if (sepIndex > 0) {
                String key = line.substring(0, sepIndex).trim();
                String value = line.substring(sepIndex + sep.length()).trim();
                return new String[]{key, value};
            }
        }

        return null;
    }

    private Book createBookFromData(Map<String, String> bookData) {
        String title = bookData.get("title");
        String author = bookData.get("author");
        String genre = bookData.get("genre");
        String publication = bookData.get("publication");
        int publicationYear = Integer.parseInt(bookData.get("publicationYear"));

        return new Book(title, author, genre, publication, publicationYear);
    }
}
