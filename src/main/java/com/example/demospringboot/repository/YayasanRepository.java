package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Yayasan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface YayasanRepository extends JpaRepository<Yayasan, Integer> {
    // Tambahkan query spesifik untuk Yayasan jika diperlukan
}
