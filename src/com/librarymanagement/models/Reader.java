package com.librarymanagement.models;

import com.librarymanagement.enums.Gender;
import com.librarymanagement.enums.Genre;

public class Reader {
    private final Long id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private Gender gender;
    private static Long i = 200L;



    public static void correctId(){
        i--;
    }

    public Reader(String fullName, String email, String phoneNumber, Gender gender) {
        this.id = i;
        setFullName(fullName);
        setEmail(email);
        setPhoneNumber(phoneNumber);
        setGender(gender);
        i++;

    }
    public Reader(Reader reader) {
        this.id = reader.id;
        this.fullName = reader.fullName;
        this.email = reader.email;
        this.phoneNumber = reader.phoneNumber;
        this.gender = reader.gender;
    }


    public void setFullName(String fullName) {
        if (fullName.isBlank()) {
            throw new IllegalArgumentException("Имя читателя не может быть пустым");
        }
        this.fullName = fullName;
    }
    public void setEmail(String email) {
        if (email.isBlank()) {
            throw new IllegalArgumentException("Email читателя не может быть пустым");
        }
        this.email = email;
    }
    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Номер телефона читателя не может быть пустым");
        }
        this.phoneNumber = phoneNumber;
    }
    public void setGender(Gender gender) {
        if (gender == null) {
            throw new IllegalArgumentException("Пол не может быть пустым");
        }
        this.gender = gender;
    }

    public void setReader(Reader reader) {
        setFullName(reader.fullName);
        setEmail(reader.email);
        setPhoneNumber(reader.phoneNumber);
        setGender(reader.gender);
    }

    public Long getId() {
        return id;
    }
    public String getEmail() {
        return email;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public Gender getGender() {
        return gender;
    }
    public String getFullName() {
        return fullName;
    }

    @Override
    public String toString() {
        return String.format(
                "Reader  ID: %d |  Name:  %s | Email:  %s | Gender:  %s ", id, fullName, email, gender
        );
    }

}
