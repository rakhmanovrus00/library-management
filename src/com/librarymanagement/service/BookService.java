package com.librarymanagement.service;

import com.librarymanagement.models.Book;
import com.librarymanagement.models.DataBase;
import com.librarymanagement.models.Library;

import java.util.ArrayList;
import java.util.List;

public class BookService {
    private final DataBase dataBase;

    public BookService(DataBase dataBase) {
        this.dataBase = dataBase;
    }

    public void saveBook(Book book) {
        for (Book b : dataBase.getBooks()) {
            if (b.equals(book)) {
                throw new IllegalArgumentException(String.format(
                        "\nКнига '%s' уже есть в базе", book.getName()
                ));
            }
        }
        dataBase.getBooks().add(book);
    }

    public void saveBookInLibrary(Long libraryId, Long bookId) {
        Library library = dataBase.getLibraryById(libraryId);
        Book book = dataBase.getBookById(bookId);
        for (Book b : library.getBooks()) {
            if (b.equals(book)) {
                throw new IllegalArgumentException(String.format(
                        "Книга '%s' уже есть в библиотеке '%s'\n",
                        book.getName(), library.getName()
                ));
            }
        }
        library.addBook(book);
        dataBase.getBooks().add(book);
    }

    public List<Book> getAllBooks(Long libraryId) {
        Library library = dataBase.getLibraryById(libraryId);
        if (library.getBooks().isEmpty()) {
            throw new IllegalArgumentException("В библиотеке '" + library.getName() + "' нету книг");
        }
        return library.getBooks();
    }

    public List<Book> getAllBooks() {
        return dataBase.getBooks();
    }

    public Book getBookById(Long libraryId, Long bookId) {
        Library library = dataBase.getLibraryById(libraryId);
        return library.getBookById(bookId);
    }

    public String deleteBook(Long libraryId, Long bookId) {
        Library library = dataBase.getLibraryById(libraryId);
        Book book = library.getBookById(bookId);
        String bookInfo = book.toString();
        library.getBooks().remove(book);
        return String.format(
                "\nКнига номер %d успешно удален из библиотеки '%s'!!\nДанные книги: %s",
                bookId, library.getName(), bookInfo
        );
    }

    public List<Book> clearBooksByLibraryId(Long libraryId) {
        Library library = dataBase.getLibraryById(libraryId);
        List<Book> deletedBooks = new ArrayList<>(library.getBooks());
        library.getBooks().clear();
        return deletedBooks;
    }


}
