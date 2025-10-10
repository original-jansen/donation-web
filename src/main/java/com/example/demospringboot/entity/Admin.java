package com.example.demospringboot.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "admin")
@DiscriminatorValue("ADMIN")
public class Admin extends User {

    //deklarasi variable
    private String department;

    //constructor
    public Admin() {}

    public Admin(String username, String password, String department) {
        super(username, password, "ADMIN");
        this.department = department;
    }

    //setter dan getter
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Admin{" +
                "id=" + getId() +
                ", username='" + getUsername() + '\'' +
                ", department='" + department + '\'' +
                '}';
    }

    @Override
    public void displayLoginMessage() {
        System.out.println("Login berhasil! Selamat datang,");
    }
}