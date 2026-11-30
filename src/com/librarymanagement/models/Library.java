package com.librarymanagement.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Library {
    private Long id;
    private String name;
    private String address;
    private final List<Book> books;
    private final List<Reader> readers;
    private static Long i = 200L;

    public static void correctId(){
        i--;
    }

    public Library(String name, String address) {
        this.id = i;
        setName(name);
        setAddress(address);
        this.books = new ArrayList<>();
        this.readers = new ArrayList<>();
        i++;
    }

    public Library(Library library) {
        this.id = library.id;
        this.name = library.name;
        this.address = library.address;
        this.books = new ArrayList<>(library.books);
        this.readers = new ArrayList<>(library.readers);
    }

    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getAddress() {
        return address;
    }
    public List<Book> getBooks() {
        return books;
    }
    public Book getBookById(Long bookId) {
        for (Book book : books) {
            if (book.getId().equals(bookId)) return book;
        }
        throw new IllegalArgumentException(String.format(
                "В библиотеке %s нету книги с ID %s!\nнеправильный ID.Попробуйте еще =)", this.name, bookId
        ));
    }
    public List<Reader> getReaders() {
        return readers;
    }
    public Reader getReaderById(Long id) {
        for (Reader reader : readers) {
            if (reader.getId().equals(id)) return reader;
        }
        throw new IllegalArgumentException("Книга не найден!\nнеправильный ID.Попробуйте еще =)");
    }

    public void setId(Long id) {
        this.id = id;
    }
    public void setName(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("Название библиотеки не может быть пустым");
        }
        this.name = name;
    }
    public void setAddress(String address) {
        if (address.isBlank()) {
            throw new IllegalArgumentException("Название адрес не может быть пустым");
        }
        this.address = address;
    }
    public void setLibrary(Library library) {
        setName(library.name);
        setAddress(library.address);
    }

    public void addBook(Book book) {
        books.add(book);
    }
    public void addReader(Reader reader) {
        readers.add(reader);
    }



    @Override
    public String toString() {
        return String.format(
                "Library  ID: %d |  Name:  %s | Address:  %s | Books:  %d | Readers:  %d", id, name, address, books.size(), readers.size()
        );
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Library library = (Library) o;
        return Objects.equals(getName(), library.getName()) && Objects.equals(getAddress(), library.getAddress());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getAddress());
    }
}
