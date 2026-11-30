package com.librarymanagement.service;

import com.librarymanagement.models.DataBase;
import com.librarymanagement.models.Library;
import com.librarymanagement.models.Reader;

import java.util.List;

public class ReaderService {
    private final DataBase dataBase;

    public ReaderService(DataBase dataBase) {
        this.dataBase = dataBase;
    }

    public void saveReader(Reader reader) {
        for (Reader r : dataBase.getReaders()) {
            if (r.equals(reader)) {
                throw new IllegalArgumentException(String.format(
                        "читатель '%s' уже есть в базе", reader.getFullName()
                ));
            }
        }
        dataBase.getReaders().add(reader);
    }

    public List<Reader> getAllReaders() {
        return dataBase.getReaders();
    }

    public Reader getReaderById(Long id) {
        return dataBase.getReaderById(id);
    }

    public Reader updateReader(Long id, Reader newReader) {
        Reader reader = dataBase.getReaderById(id);
        Reader oldReader = new Reader(reader);
        reader.setReader(newReader);
        Reader.correctId();
        return oldReader;
    }

    public void assignReaderToLibrary(Long libraryId, Long readerId) {
        Reader reader = getReaderById(readerId);
        Library library = dataBase.getLibraryById(libraryId);
        library.addReader(reader);
    }

}
