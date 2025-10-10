package com.example.demospringboot.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "donatur")
@DiscriminatorValue("DONATUR")
public class Donatur extends User {

    //deklarasi variable
    private String phoneNumber;

    //constructor
    public Donatur() {}

    public Donatur(String username, String password, String phoneNumber) {
        super(username, password, "DONATUR");
        this.phoneNumber = phoneNumber;
    }

    //setter dan getter
    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return "Donatur{" +
                "id=" + getId() +
                ", username='" + getUsername() + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }

    @Override
    public void displayLoginMessage() {
        System.out.println("Login berhasil! Selamat datang,");
    }
}