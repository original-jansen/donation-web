package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, Integer> {
    // Tambahkan query spesifik untuk Admin jika diperlukan
}
