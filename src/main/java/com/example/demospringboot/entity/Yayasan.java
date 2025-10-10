package com.example.demospringboot.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "yayasan")
@DiscriminatorValue("YAYASAN")
public class Yayasan extends User {
    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Campaign> campaigns = new ArrayList<>();

    public void addCampaign(Campaign campaign) {
    campaigns.add(campaign);
    campaign.setOwner(this);
    }

    //deklarasi variable
    private String organizationName;
    private String address;

    //constructor
    public Yayasan() {}

    public Yayasan(String username, String password, String organizationName, String address) {
        super(username, password, "YAYASAN");
        this.organizationName = organizationName;
        this.address = address;
    }

    //setter dan getter
    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Yayasan{" +
                "id=" + getId() +
                ", username='" + getUsername() + '\'' +
                ", organizationName='" + organizationName + '\'' +
                ", address='" + address + '\'' +
                '}';
    }

    @Override
    public void displayLoginMessage() {
        System.out.println("Login berhasil! Selamat datang,");
    }
}