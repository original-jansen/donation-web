package com.example.demospringboot.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "history")
public class History {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "donatur_id", nullable = false)
    private Donatur donatur;

    @ManyToOne
    @JoinColumn(name = "campaign_id", nullable = false)
    private Campaign campaign;

    @Column(nullable = false)
    private double amount;

    @Column(nullable = false)
    private LocalDateTime donationDate;
    

    public History() {}

    public History(Donatur donatur, Campaign campaign, double amount, LocalDateTime donationDate) {
        this.donatur = donatur;
        this.campaign = campaign;
        this.amount = amount;
        this.donationDate = donationDate;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Donatur getDonatur() {
        return donatur;
    }

    public void setDonatur(Donatur donatur) {
        this.donatur = donatur;
    }

    public Campaign getCampaign() {
        return campaign;
    }

    public void setCampaign(Campaign campaign) {
        this.campaign = campaign;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDateTime getDonationDate() {
        return donationDate;
    }

    public void setDonationDate(LocalDateTime donationDate) {
        this.donationDate = donationDate;
    }
}