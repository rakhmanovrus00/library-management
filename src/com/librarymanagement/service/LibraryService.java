package com.librarymanagement.service;

import com.librarymanagement.models.Book;
import com.librarymanagement.models.DataBase;
import com.librarymanagement.models.Library;
import com.librarymanagement.models.Reader;

import java.util.List;

public class LibraryService {
    private final DataBase dataBase;

    public LibraryService(DataBase dataBase) {
        this.dataBase = dataBase;
    }

    private void check(Library library) {
        for (Library l : dataBase.getLibraries()) {
            if (l.equals(library)) {
                throw new IllegalArgumentException(String.format(
                        "библиотека '%s' уже есть в базе", library.getName()
                ));
            }
        }
    }

    public List<Library> saveLibrary(List<Library> libraries) {
        for (Library library : libraries) {
            check(library);
            dataBase.getLibraries().add(library);
        }
        return dataBase.getLibraries();
    }

    public void saveLibrary(Library library) {
        check(library);
        dataBase.getLibraries().add(library);
    }

    public List<Library> getAllLibraries() {
        return dataBase.getLibraries();
    }

    public Library getLibraryById(Long id) {
        return dataBase.getLibraryById(id);
    }

    public Library updateLibrary(Long id, Library newLibrary) {
        Library library = dataBase.getLibraryById(id);
        Library oldLibrary = new Library(library);
        library.setLibrary(newLibrary);
        Library.correctId();
        return oldLibrary;
    }

    public String deleteLibrary(Long id) {
        Library library = dataBase.getLibraryById(id);
        String libraryInfo = library.toString();
        dataBase.getLibraries().remove(library);
        return String.format(
                "\nБиблиотека номер %d успешно удален!!\nДанные библиотеки: %s",
                id, libraryInfo
        );
    }

}