package com.example.demospringboot.service;

import com.example.demospringboot.entity.Donatur;
import com.example.demospringboot.entity.User;
import com.example.demospringboot.entity.Yayasan;
import com.example.demospringboot.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Autentikasi pengguna
    public User authenticate(String username, String password) {
        return userRepository.findByUsernameAndPassword(username, password)
                .orElse(null); // Kembalikan null jika username/password salah
    }

    // Cari user berdasarkan username
    public User findUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElse(null); // Kembalikan null jika username tidak ditemukan
    }

    // Cari user berdasarkan ID
    public User findUserById(int id) {
        return userRepository.findById(id)
                .orElse(null); // Kembalikan null jika ID tidak ditemukan
    }

    // Dapatkan semua pengguna (termasuk Donatur, Yayasan, dan Admin)
    public List<User> getAllUsers() {
        return userRepository.findAll(); // Polymorphic query otomatis
    }

    // Dapatkan semua pengguna berdasarkan role
    public List<User> getUsersByRole(String role) {
        return userRepository.findByRole(role);
    }

    // Hapus pengguna berdasarkan ID
    public void deleteUserById(int userId) {
        userRepository.deleteById(userId);
    }

     // Metode untuk registrasi Donatur
    public void registerDonatur(Donatur donatur) {
        // Validasi username unik
        if (userRepository.findByUsername(donatur.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username sudah digunakan");
        }

        // Set role Donatur
        donatur.setRole("DONATUR");

        // Simpan donatur
        userRepository.save(donatur);
    }

    public void registerYayasan(Yayasan yayasan) {
        // Validasi username unik
        if (userRepository.findByUsername(yayasan.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username sudah digunakan.");
        }

        // Set role untuk Yayasan
        yayasan.setRole("YAYASAN");

        // Simpan yayasan
        userRepository.save(yayasan);
    }
}
