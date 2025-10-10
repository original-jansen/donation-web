package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Donatur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DonaturRepository extends JpaRepository<Donatur, Integer> {
    // Tambahkan query spesifik untuk Donatur jika diperlukan
}
