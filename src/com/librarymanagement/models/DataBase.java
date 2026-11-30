package com.librarymanagement.models;

import java.util.ArrayList;
import java.util.List;

public class DataBase {
    private final List<Library> libraries;
    private final List<Book> books;
    private final List<Reader> readers;

    public DataBase() {
        libraries = new ArrayList<>();
        books = new ArrayList<>();
        readers = new ArrayList<>();
    }

    public List<Book> getBooks() {
        return books;
    }
    public Book getBookById(Long id) {
        for (Book book : books) {
            if (book.getId().equals(id)) return book;
        }
        throw new IllegalArgumentException("Книга не найден!\nнеправильный ID.Попробуйте еще =)");
    }

    public List<Reader> getReaders() {
        return readers;
    }
    public Reader getReaderById(Long id) {
        for (Reader reader : readers) {
            if (reader.getId().equals(id)) return reader;
        }
        throw new IllegalArgumentException("Читатель не найден!\nнеправильный ID.Попробуйте еще =)");
    }

    public List<Library> getLibraries() {
        return libraries;
    }
    public Library getLibraryById(Long id) {
        for (Library library : libraries) {
            if (library.getId().equals(id)) return library;
        }
        throw new IllegalArgumentException("Библиотека не найден!\nнеправильный ID.Попробуйте еще =)");
    }











}
