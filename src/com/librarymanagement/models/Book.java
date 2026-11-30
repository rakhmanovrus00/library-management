package com.librarymanagement.models;

import com.librarymanagement.enums.Genre;

import java.util.Objects;

public class Book{
    private Long id;
    private String name;
    private String author;
    private Genre genre;
    private static Long i = 200L;

    public static void correctId(){
        i--;
    }

    public Book(String name, String author, Genre genre) {
        this.id = i;
        setName(name);
        setAuthor(author);
        setGenre(genre);
        i++;
    }

    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getAuthor() {
        return author;
    }
    public Genre getGenre() {
        return genre;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public void setName(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("Название книги не может быть пустым");
        }
        this.name = name;
    }
    public void setAuthor(String author) {
        if (author.isBlank()) {
            throw new IllegalArgumentException("Название автора не может быть пустым");
        }
        this.author = author;
    }
    public void setGenre(Genre genre) {
        if (genre == null) {
            throw new IllegalArgumentException("Жанр не может быть пустым");
        }
        this.genre = genre;
    }

    @Override
    public String toString() {
        return String.format(
                "Book  ID: %d |  Name:  %s | Author:  %s | Genre:  %s ", id, name, author, genre
        );
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(getName(), book.getName()) && Objects.equals(getAuthor(), book.getAuthor()) && getGenre() == book.getGenre();
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getAuthor(), getGenre());
    }
}
