package com.example.demospringboot.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "campaign")
public class Campaign {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String title;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private double targetAmount;

    @Column(nullable = false)
    private double collectedAmount;

    @Column(nullable = false)
    private boolean active; // Properti active untuk status kampanye

    @ManyToOne
    @JoinColumn(name = "yayasan_id", nullable = false) // Relasi ke tabel Yayasan
    private Yayasan owner;

    public Campaign() {}

    //constructor
    public Campaign(String title, String description, double targetAmount, double collectedAmount, boolean active, Yayasan owner) {
        this.title = title;
        this.description = description;
        this.targetAmount = targetAmount;
        this.collectedAmount = collectedAmount;
        this.active = active;
        this.owner = owner;
    }

    ////setter dan getter
    public int getId() {return id;}

    public void setId(int id) {this.id = id;}

    public String getTitle() {return title;}

    public void setTitle(String title) {this.title = title;}

    public String getDescription() {return description;}

    public void setDescription(String description) {this.description = description;}

    public double getTargetAmount() {return targetAmount;}

    public void setTargetAmount(double targetAmount) {this.targetAmount = targetAmount;}

    public double getCollectedAmount() {return collectedAmount;}

    public void setCollectedAmount(double collectedAmount) {this.collectedAmount = collectedAmount;}

    public boolean isActive() {return active;}

    public void setActive(boolean active) {this.active = active;}

    public Yayasan getOwner() {return owner;}

    public void setOwner(Yayasan owner) {this.owner = owner;}
    

    // Tambahkan metode utilitas untuk memperbarui collectedAmount
    public void addDonation(double amount) {
        if (amount > 0) {
            this.collectedAmount += amount;

            // Nonaktifkan campaign jika target tercapai
            if (this.collectedAmount >= this.targetAmount) {
                this.active = false;
            }
        }
    }
}