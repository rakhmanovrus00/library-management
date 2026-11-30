package com.librarymanagement;

import com.librarymanagement.enums.Gender;
import com.librarymanagement.enums.Genre;
import com.librarymanagement.models.Book;
import com.librarymanagement.models.DataBase;
import com.librarymanagement.models.Library;
import com.librarymanagement.models.Reader;
import com.librarymanagement.service.BookService;
import com.librarymanagement.service.LibraryService;
import com.librarymanagement.service.ReaderService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    static DataBase dataBase = new DataBase();
    static LibraryService libraryService = new LibraryService(dataBase);
    static BookService bookService = new BookService(dataBase);
    static ReaderService readerService = new ReaderService(dataBase);


    public static void showMenu() {
        while (true) {
            try {
                System.out.println("\n================ LBM ================");
                System.out.println("\t1. LIBRARY\t\t\t\t- Операции билиотек");
                System.out.println("\t2. BOOK\t\t\t\t\t- Операции книг");
                System.out.println("\t3. READER\t\t\t\t- Операции читателей");
                System.out.println("\t0. LOG OUT");
                System.out.println("=====================================");
                int choice = readInt("Command: ");

                switch (choice) {
                    case 1 -> libraryMenu();
                    case 2 -> bookMenu();
                    case 3 -> readerMenu();
                    case 0 -> {
                        System.out.println("Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid option!");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }

    public static void libraryMenu() {
        while (true) {
            try {

                System.out.println("\n\t---- Library ----");
                System.out.println("\t1. SAVE LIBRARY\t\t\t\t\t- Добавить библиотеку");
                System.out.println("\t2. GET ALL LIBRARIES\t\t\t- Показать список библиотек");
                System.out.println("\t3. GET LIBRARY BY ID\t\t\t- Найти библиотеку по id");
                System.out.println("\t4. UPDATE LIBRARY\t\t\t\t- Изменить библиотеку по id");
                System.out.println("\t5. DELETE LIBRARY\t\t\t\t- Удалить библиотеку по id");
                System.out.println("\t0. BACK TO MAIN MENU");
                int choice = readInt("\tCommand: ");


                switch (choice) {
                    case 1 -> {
                        System.out.println("\nВведите данные новой библиотки");
                        Library library = new Library(readString("Имя: "), readString("Адрес: "));
                        libraryService.saveLibrary(library);
                        System.out.printf("Библиотека '%s' успешно добавлен в базу\n", library.getName());

                    }
                    case 2 -> {
                        List<Library> libraryList = libraryService.getAllLibraries();
                        if (libraryList.isEmpty()) {
                            System.out.println("\nБаза пуста");
                        } else {
                            System.out.println("\n===== LIBRARY LIST =====");
                            for (Library library : libraryList) {
                                System.out.println(library);
                            }
                        }
                    }
                    case 3 -> {
                        Library library = libraryService.getLibraryById(readLong("\nLibrary ID: "));
                        System.out.println("\n  " + library);
                        System.out.println("----BOOKS");
                        library.getBooks().forEach(System.out::println);
                        System.out.println("\n----READERS");
                        library.getReaders().forEach(System.out::println);
                    }
                    case 4 -> {
                        System.out.println("\nВведи ID библиотеки который хотите заменить");
                        Long id = readLong("ID: ");
                        System.out.println("Введите данные новой библиотки");
                        Library library = libraryService.updateLibrary(id, new Library(readString("Имя: "), readString("Адрес: ")));
                        System.out.println("\nБиблиотека успешно обновлен на новые данные");
                        System.out.println("Старые данные: " + library);
                    }
                    case 5 -> {
                        System.out.println("\nВведи ID библиотеку который хочешь удалить");
                        Long id = readLong("ID: ");
                        String message = libraryService.deleteLibrary(id);
                        System.out.println(message);
                    }
                    case 0 -> {
                        return;
                    }
                    default -> System.out.println("\nInvalid option!");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("\nERROR: " + e.getMessage());
            }
        }
    }

    public static void bookMenu() {
        while (true) {
            try {

                System.out.println("\n\t---- Book ----");
                System.out.println("\t1. SAVE BOOK\t\t\t\t\t\t\t\t- Добавить книгу в базу");
                System.out.println("\t2. SAVE BOOK IN LIBRARY\t\t\t\t\t\t- Добавить книгу в библиотеку");
                System.out.println("\t3. GET ALL BOOKS IN LIBRARY\t\t\t\t\t- Показать список книг библиотеки");
                System.out.println("\t4. GET ALL BOOKS\t\t\t\t\t\t\t- Показать список всех книг");
                System.out.println("\t5. GET BOOK BY ID\t\t\t\t\t\t\t- Найти книгу по id");
                System.out.println("\t6. DELETE BOOK\t\t\t\t\t\t\t\t- Удалить книгу по id");
                System.out.println("\t7. DELETE ALL BOOKS IN LIBRARY\t\t\t\t- Удалить все книги библиотеки");
                System.out.println("\t0. BACK TO MAIN MENU");
                int choice = readInt("\tCommand: ");


                switch (choice) {
                    case 1 -> {
                        System.out.println("Введите данные книги");
                        Book book = new Book(readString("Название: "), readString("Автор: "), readGenre());
                        bookService.saveBook(book);
                        System.out.println("Книга успешно добавлен в базу");
                    }
                    case 2 -> {
                        try {
                            Long libraryId = readLong("\nВведите ID библиотеки: ");
                            bookService.saveBookInLibrary(libraryId, readLong("\nВведите ID книги: "));
                            System.out.printf("Книга успешно добавлен в библиатеку '%s'\n", dataBase.getLibraryById(libraryId).getName());
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    case 3 -> {
                        Long id = readLong("\nВведите ID библиотеки: ");
                        List<Book> bookList = bookService.getAllBooks(id);
                        System.out.println("\n  Библиотека '" + dataBase.getLibraryById(id).getName() + "'");
                        bookList.forEach(System.out::println);
                    }
                    case 4 -> {
                        List<Book> bookList = bookService.getAllBooks();
                        if (bookList.isEmpty()) {
                            System.out.println("\nБаза пуста");
                        } else {
                            System.out.println("\n===== BOOK LIST =====");
                            bookList.forEach(System.out::println);
                        }
                    }
                    case 5 -> {
                        Long libraryId = readLong("\nВведите ID библиотеки: ");
                        Long bookId = readLong("Введите ID книги:");
                        Book book = bookService.getBookById(libraryId, bookId);
                        System.out.println("\n  " + book);
                    }
                    case 6 -> {
                        Long libraryId = readLong("\nВведите ID библиотеки: ");
                        Long bookId = readLong("Введите ID книги: ");
                        String message = bookService.deleteBook(libraryId, bookId);
                        System.out.println(message);

                    }
                    case 7 -> {
                        Long libraryId = readLong("\nВведите ID библиотеки: ");
                        List<Book> deletedBooks = bookService.clearBooksByLibraryId(libraryId);
                        System.out.printf("Все книги успешно удален из библиотеки '%s'!!\n     Список удаленных книг\n", dataBase.getLibraryById(libraryId).getName());
                        deletedBooks.forEach(System.out::println);
                    }
                    case 0 -> {
                        return;
                    }
                    default -> System.out.println("Invalid option!");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("\nERROR: " + e.getMessage());
            }
        }
    }

    public static void readerMenu() {
        while (true) {
            try {
                System.out.println("\n\t---- Reader ----");
                System.out.println("\t1. SAVE READER\t\t\t\t\t- Добавить читателя в базу");
                System.out.println("\t2. GET ALL READERS\t\t\t\t\t- Показать список читателей");
                System.out.println("\t3. GET READER BY ID\t\t\t\t\t- Найти читалеля по id");
                System.out.println("\t4. UPDATE READER BY ID\t\t\t\t\t- Изменить читалеля по id");
                System.out.println("\t5. ADD READER TO LIB\t\t\t\t\t- Добавить читателя в библиотеку");
                System.out.println("\t0. BACK TO MAIN MENU");
                int choice = readInt("\tCommand: ");


                switch (choice) {
                    case 1 -> {
                        System.out.println("\nВведите данные читателя");
                        Reader reader = new Reader(readString("Полное имя: "), readString("email: "), readString("Номер телефона:"), readGender());
                        readerService.saveReader(reader);
                        System.out.printf("Читатель '%s' успешно добавлен в базу\n", reader.getFullName());
                    }
                    case 2 -> {
                        List<Reader> readerList = readerService.getAllReaders();
                        if (readerList.isEmpty()) {
                            System.out.println("\nБаза пуста");
                        } else {
                            System.out.println("\n===== READER LIST =====");
                            readerList.forEach(System.out::println);
                        }
                    }
                    case 3 -> {
                        Reader reader = readerService.getReaderById(readLong("\nВведите ID читателя: "));
                        System.out.println("\n  " + reader);
                    }
                    case 4 -> {
                        System.out.println("\nВведи ID читателя которого хотите заменить");
                        Long id = readLong("ID: ");
                        System.out.println("Введите данные нового читателя");
                        Reader reader = readerService.updateReader(id, new Reader(readString("Полное имя: "), readString("email: "), readString("Номер телефона:"), readGender()));
                        System.out.println("\nЧитателю успешно обновлен на новые данные");
                        System.out.println("Старые данные: " + reader);
                    }
                    case 5 -> {
                        Long libraryId = readLong("\nВведите ID библиотеки: ");
                        Long readerId = readLong("Введите ID читателя: ");
                        readerService.assignReaderToLibrary(libraryId, readerId);
                        System.out.printf("Читатель успешно добавлен в библиатеку '%s'\n", dataBase.getLibraryById(libraryId).getName());
                    }
                    case 0 -> {
                        return;
                    }
                    default -> System.out.println("Invalid option!");
                }

            } catch (IllegalArgumentException e) {
                System.out.println("\nERROR: " + e.getMessage());
            }
        }
    }

    public static Long readLong(String message) {
        try {
            System.out.print(message);
            return Long.parseLong(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Пишите правильный ID!");
        }
    }

    public static int readInt(String message) {
        try {
            System.out.print(message);
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Пишите число");
        }
    }

    private static String readString(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private static Genre readGenre() {


        System.out.print("варианты: ");
        for (Genre value : Genre.values()) {
            System.out.print(value + " | ");
        }

        System.out.println("жанр: ");
        try {
            return Genre.valueOf(scanner.nextLine().trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Жанр не найден");
        }

    }

    private static Gender readGender() {

        System.out.print("варианты: ");
        for (Gender value : Gender.values()) {
            System.out.print(value + " | ");
        }

        System.out.println("пол: ");
        try {
            return Gender.valueOf(scanner.nextLine().trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Пол не найден");
        }

    }

    public static void main(String[] args) {
        List<Library> libraries = new ArrayList<>(Arrays.asList(
                new Library("Айтматов", "Шакиров 275"),
                new Library("Билим Нуру", "Шакиров 14"),
                new Library("Жаны Муун", "Ибраимова 28"),
                new Library("Арабаев", "6мик 18")
        ));
        libraryService.saveLibrary(libraries);

        System.out.println("\n************ ЗДРАСТВУЙТЕ! ************");
        showMenu();
    }
}

