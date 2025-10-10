package com.example.demospringboot.repository;

import com.example.demospringboot.entity.History;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HistoryRepository extends JpaRepository<History, Integer> {

    // Ambil riwayat donasi berdasarkan donaturId
    List<History> findByDonaturId(int donaturId);

     // Ambil semua history terkait dengan campaign
     List<History> findByCampaignId(int campaignId);
}


