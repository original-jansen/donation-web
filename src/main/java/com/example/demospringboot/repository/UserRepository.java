package com.example.demospringboot.repository;

import com.example.demospringboot.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    // Cari user berdasarkan username dan password
    Optional<User> findByUsernameAndPassword(String username, String password);

    // Cari user berdasarkan username
    Optional<User> findByUsername(String username);

    // Cari semua user berdasarkan role
    @Query("SELECT u FROM User u WHERE u.role = ?1")
    List<User> findByRole(String role);


    
}
